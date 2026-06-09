def call(String Project, String ImageTag, string dockerhubuser){
  withCredentials([usernamePassword(credentialsId: 'dockerHubCred', passwordVariable: 'dockerHubPass', userVariable: 'dockerHubUser')]){
    sh "docker login -u "${dockerHubUser}" -p "${dockerHubPass}" 
  }
  sh "docker push ${dockerHubUser}"/${Project}:${ImageTag}
}
