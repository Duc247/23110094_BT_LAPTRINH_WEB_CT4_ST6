package vn.iostart.models;
import java.io.Serializable;

public class UsersModel implements Serializable{

		private int id;
		private String username;
		private String email;
		private String fullname;
		private String images;
		private String passwords;
		private int roleid;

		public int getRoleid() {
			return roleid;
		}
		public void setRoleid(int role) {
			this.roleid = role;
		}
		public UsersModel() {
			super();
		}
		public UsersModel(int id, String username, String email, String fullname, String images, String passwords) {
			super();
			this.id = id;
			this.username = username;
			this.email = email;
			this.fullname = fullname;
			this.images = images;
			this.passwords = passwords;
		}
		public UsersModel(String username, String email, String passwords) {
			super();
			this.username = username;
			this.email = email;
			this.passwords = passwords;
		}
		public UsersModel(int id, String username, String email, String fullname, String images, String passwords,
				int roleid) {
			super();
			this.id = id;
			this.username = username;
			this.email = email;
			this.fullname = fullname;
			this.images = images;
			this.passwords = passwords;
			this.roleid = roleid;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getFullname() {
			return fullname;
		}
		public void setFullname(String fullname) {
			this.fullname = fullname;
		}
		public String getImages() {
			return images;
		}
		public void setImages(String images) {
			this.images = images;
		}
		public String getPasswords() {
			return passwords;
		}
		public void setPasswords(String passwords) {
			this.passwords = passwords;
		}
		@Override
		public String toString() {
			return "UsersModel [id=" + id + ", username=" + username + ", email=" + email + ", fullname=" + fullname
					+ ", images=" + images + ", passwords=" + passwords + "]";
		}
		
		
		
}
