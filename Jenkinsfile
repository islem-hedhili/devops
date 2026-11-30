pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        IMAGE_LOCAL  = 'backend-app:latest'
        IMAGE_REMOTE = 'islemhedhili/backend-app:latest'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test Maven') {
            steps {
                sh 'mvn -B clean package -Dmaven.test.failure.ignore=true'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $IMAGE_LOCAL .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker tag $IMAGE_LOCAL $IMAGE_REMOTE
                        docker push $IMAGE_REMOTE
                    '''
                }
            }
        }

        stage('Deploiement MySQL') {
            steps {
                sh '''
                    docker network create devops-net || true
                    docker rm -f mysql || true
                    docker run -d --name mysql --network devops-net \
                        -e MYSQL_ROOT_PASSWORD=root \
                        -e MYSQL_DATABASE=devops_db \
                        -v mysql-data:/var/lib/mysql \
                        mysql:8.0
                    for i in $(seq 1 40); do
                        if docker exec mysql mysqladmin ping -h localhost -uroot -proot --silent; then
                            echo "MySQL est pret"
                            break
                        fi
                        sleep 3
                    done
                    sleep 10
                '''
            }
        }

        stage('Deploiement backend-app') {
            steps {
                withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        docker stop backend-app || true
                        docker rm backend-app || true
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker pull $IMAGE_REMOTE
                        docker run -d --name backend-app --network devops-net \
                            --restart on-failure:10 \
                            -p 8081:8080 \
                            -e "SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/devops_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true" \
                            -e SPRING_DATASOURCE_USERNAME=root \
                            -e SPRING_DATASOURCE_PASSWORD=root \
                            -e SPRING_JPA_HIBERNATE_DDL_AUTO=update \
                            $IMAGE_REMOTE
                    '''
                }
            }
        }

        stage('Verification') {
            steps {
                sh '''
                    sleep 25
                    docker ps
                    docker logs backend-app
                '''
            }
        }
    }
}