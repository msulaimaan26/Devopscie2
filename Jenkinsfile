pipeline {
  agent any
  tools {
    jdk 'JDK'
    maven 'Maven'
  }
  stages {
    stage('Checkout') {
      steps {
        git branch: 'main', url: 'https://github.com'
      }
    }
    stage('Build & Test') {
      steps {
        bat 'mvn clean verify'
      }
      post {
        always {
          junit 'target/surefire-reports/*.xml'
        }
      }
    }
    stage('SonarQube Analysis') {
      steps {
        withSonarQubeEnv('SonarQube-Local') {
          bat 'mvn sonar:sonar'
        }
      }
    }
  }
}
