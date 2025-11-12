package vn.iostart.service.impl;

import vn.iostart.dao.IUserDao;
import vn.iostart.dao.impl.UsersDaoImpl;
import vn.iostart.models.UsersModel;
import vn.iostart.service.UserService;

public class UserServiceImpL implements UserService {
	IUserDao userDao = new UsersDaoImpl();

	public UserServiceImpL() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	
	
	@Override
	public UsersModel get(String username) {
		return userDao.get(username);
	}

	@Override
	public UsersModel login(String username, String password) {
		UsersModel user = this.get(username); if (user != null && password.equals(user.getPasswords())) 
		{ return user; 
		} 
		return null;
	}

	
	

	

}
