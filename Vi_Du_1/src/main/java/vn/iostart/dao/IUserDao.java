package vn.iostart.dao;

import java.util.List;

import vn.iostart.models.UsersModel; 

public interface IUserDao {
	List<UsersModel>  findAll();
	UsersModel findById(int id);
	void insert(UsersModel user);
	UsersModel findByUserName(String username);
	UsersModel  get(String username);
}
