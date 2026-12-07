package model;

public class User {
     
	    private int uId;
	    private String uName;
	    private String address;
	    private long mobileNo;
	    private String aadharCard;
	    private String panCard;
	    private String email;
	    
	    
	    
		public int getuId() {
			return uId;
		}
		public void setuId(int uId) {
			this.uId = uId;
		}
		public String getuName() {
			return uName;
		}
		public void setuName(String uName) {
			this.uName = uName;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public long getMobileNo() {
			return mobileNo;
		}
		public void setMobileNo(long mobileNo) {
			this.mobileNo = mobileNo;
		}
		public String getAadharCard() {
			return aadharCard;
		}
		public void setAadharCard(String aadharCard) {
			this.aadharCard = aadharCard;
		}
		public String getPanCard() {
			return panCard;
		}
		public void setPanCard(String panCard) {
			this.panCard = panCard;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
	   
		@Override
		public String toString() {
			return "User [uId=" + uId + ", uName=" + uName + ", address=" + address + ", mobileNo=" + mobileNo
					+ ", aadharCard=" + aadharCard + ", panCard=" + panCard + ", email=" + email + "]";
		}
	    

}
