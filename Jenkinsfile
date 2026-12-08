pipeline {
    agent any

    stages {
        stage('GIT') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Tests Unitaires') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Tests Statiques') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=devops-backend -Dsonar.projectName=devops-backend'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                        TASK_URL=$(grep ceTaskUrl target/sonar/report-task.txt | cut -d= -f2-)
                        for i in $(seq 1 30); do
                            STATUS=$(curl -s -u "$SONAR_AUTH_TOKEN:" "$TASK_URL" | grep -o '"status":"[A-Z_]*"' | head -1 | cut -d'"' -f4)
                            echo "Etat de l'analyse SonarQube : $STATUS"
                            [ "$STATUS" = "SUCCESS" ] && break
                            if [ "$STATUS" = "FAILED" ] || [ "$STATUS" = "CANCELED" ]; then exit 1; fi
                            sleep 5
                        done
                        ANALYSIS_ID=$(curl -s -u "$SONAR_AUTH_TOKEN:" "$TASK_URL" | grep -o '"analysisId":"[^"]*"' | cut -d'"' -f4)
                        QG=$(curl -s -u "$SONAR_AUTH_TOKEN:" "$SONAR_HOST_URL/api/qualitygates/project_status?analysisId=$ANALYSIS_ID" | grep -o '"status":"[A-Z]*"' | head -1 | cut -d'"' -f4)
                        echo "Quality Gate : $QG"
                        [ "$QG" = "OK" ]
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t islemhedhili/backend-app:latest .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                    sh 'docker push islemhedhili/backend-app:latest'
                }
            }
        }

        stage('Deploy with Docker Compose') {
            steps {
                sh 'docker compose down || true'
                sh 'docker compose pull'
                sh 'docker compose up -d'
            }
        }

        stage('Verification') {
            steps {
                sh 'sleep 30'
                sh 'docker ps'
                sh 'docker logs --tail 50 mysql-db'
                sh 'docker logs --tail 80 backend-app'
            }
        }
    }
}
