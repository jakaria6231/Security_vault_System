package cybervault;

public class User {

        private String userID;
        private String maxPass;
        private String fileName;

        public String getUserID () {
        return userID;
    }

        public void setUserID (String n){
        this.userID = n;
    }

        public String getMaxPass () {
        return maxPass;
    }

        public void setMaxPass (String p){
        this.maxPass = p;
    }

        public String getFileName(){ return fileName;}

        public void setFileName(String FN) { this.fileName = FN;}

}
