package vn.iostart.service;

import vn.iostart.models.UsersModel;

public interface UserService {
	UsersModel login(String username, String password);
	UsersModel get (String username);
}
