def call(String GitUrl, String branch){
  echo "This is cloning of code"
  git url: "${GitUrl}", branch: "${branch}"
  echo "Code cloning successfully"
}
