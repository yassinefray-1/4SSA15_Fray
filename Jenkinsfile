pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test Maven') {
            steps {
                dir('backend') {
                    sh 'mvn clean package'
                }
            }
        }
        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                        sh '''
                            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -Dsonar.projectKey=4SSA15_Fray \
                              -Dsonar.projectName=4SSA15_Fray \
                              -Dsonar.host.url=http://localhost:9000
                        '''
                    }
                }
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest ./backend'
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker tag backend-app:latest $DOCKER_USER/backend-app:latest
                        docker push $DOCKER_USER/backend-app:latest || docker push $DOCKER_USER/backend-app:latest || docker push $DOCKER_USER/backend-app:latest
                    '''
                }
            }
        }
        stage('Frontend Build & Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        docker build -t $DOCKER_USER/frontend-app:latest ./frontend
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker push $DOCKER_USER/frontend-app:latest || docker push $DOCKER_USER/frontend-app:latest
                    '''
                }
            }
        }
        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker network create devops-net || true
                    docker rm -f mysql || true
                    docker run -d --name mysql --network devops-net \
                      -e MYSQL_ROOT_PASSWORD=root \
                      -e MYSQL_DATABASE=test_db \
                      -v mysql_data:/var/lib/mysql \
                      mysql:8.0
                    for i in $(seq 1 60); do
                      if docker exec mysql mysql -h 127.0.0.1 -uroot -proot -e 'SELECT 1' test_db >/dev/null 2>&1; then
                        echo "MySQL is ready"
                        exit 0
                      fi
                      echo "Waiting for MySQL ($i)..."
                      sleep 5
                    done
                    echo "MySQL did not become ready"
                    exit 1
                '''
            }
        }
        stage('Deploy backend-app') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker rm -f backend-app || true
                        docker pull $DOCKER_USER/backend-app:latest
                        docker run -d --name backend-app --network devops-net \
                          --restart on-failure \
                          -p 8081:8080 \
                          -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true" \
                          -e SPRING_DATASOURCE_USERNAME=root \
                          -e SPRING_DATASOURCE_PASSWORD=root \
                          $DOCKER_USER/backend-app:latest
                    '''
                }
            }
        }
        stage('Deploy frontend-app') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        docker rm -f frontend-app || true
                        docker run -d --name frontend-app --network devops-net \
                          --restart on-failure -p 4200:80 $DOCKER_USER/frontend-app:latest
                    '''
                }
            }
        }
        stage('Verify') {
            steps {
                sh '''
                    sleep 45
                    docker ps
                    docker logs backend-app | tail -30
                '''
            }
        }
    }
}
