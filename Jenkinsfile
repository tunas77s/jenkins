pipeline {
    agent any

    environment {
        DOCKER_IMAGE = "kimmin671/spring-jenkins:latest"
        DEPLOYMENT_FILE = "/var/lib/jenkins/k8s/deployment.yaml"
        DEPLOYMENT_NAME = "myapp-deployment"
    }

    stages {

        // GitHub 저장소에서 소스 코드 가져오기
        stage('Check Out') {
            steps {
                echo 'Git Checkout'
                checkout scm
            }
        }

        // Gradle 실행 권한 부여
        stage('Gradle Permission') {
            steps {
                sh '''
                    chmod +x gradlew
                '''
            }
        }

        // Gradle Build 및 JAR 파일 생성
        stage('Gradle Build') {
            steps {
                sh '''
                    ./gradlew clean build
                '''
            }
        }

        // Docker 이미지 생성
        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t ${DOCKER_IMAGE} .
                '''
            }
        }

        // Docker Hub 로그인
        stage('Docker Login') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub_info',
                    usernameVariable: 'DH_USER',
                    passwordVariable: 'DH_PASS'
                )]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                    '''
                }
            }
        }

        // Docker Hub에 이미지 업로드
        stage('Docker Push') {
            steps {
                sh '''
                    docker push ${DOCKER_IMAGE}
                '''
            }
        }

        // Minikube에 Spring Boot 애플리케이션 배포
        stage('Deploy to Minikube') {
            steps {
                sh '''
                    sudo -H -u sist /usr/local/bin/kubectl --context=minikube apply -f ${DEPLOYMENT_FILE}

                    sudo -H -u sist /usr/local/bin/kubectl --context=minikube rollout restart deployment/${DEPLOYMENT_NAME}

                    sudo -H -u sist /usr/local/bin/kubectl --context=minikube rollout status deployment/${DEPLOYMENT_NAME} --timeout=300s
                '''
            }
        }

        // Kubernetes 리소스 확인
        stage('Check Kubernetes Resources') {
            steps {
                sh '''
                    sudo -H -u sist /usr/local/bin/kubectl --context=minikube get all
                '''
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline Success!'
        }

        failure {
            echo 'CI/CD Pipeline Failed!'
        }

        always {
            sh '''
                docker logout || true
            '''
        }
    }
}