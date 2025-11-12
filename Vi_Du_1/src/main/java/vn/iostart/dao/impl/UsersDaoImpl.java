package vn.iostart.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vn.iostart.config.DBMySQLConnect;
import vn.iostart.dao.IUserDao;
import vn.iostart.models.UsersModel;

public class UsersDaoImpl extends DBMySQLConnect implements IUserDao {
	public Connection conn = null;
	public PreparedStatement ps = null;
	public ResultSet rs = null;
	
	@Override
	public List<UsersModel> findAll() {

		String sql = "select * from users";

		List<UsersModel> list = new ArrayList<>(); // Tạo 1 list để truyền dữ liệu
		
		try {
			conn = super.getDatabaseConnection(); // Kết nối database
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) { // Next từng DÒNG cuối tới cuối bảng
				list.add(
						new UsersModel(
									rs.getInt("ID"), 
									rs.getString("username"), 
									rs.getString("email"), 
									rs.getString("fullname"), 
									rs.getString("images"),
									rs.getString("password"),
									rs.getInt("roleid")));} // Add vào list}
			return list;

		} catch (Exception  a) {
			
			a.printStackTrace();
		}

		return null;
	}

	@Override
	public UsersModel findById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insert(UsersModel user) {
		// TODO Auto-generated method stub
		
	}
	
	public static void main(String[] args) {
	    UsersDaoImpl userDao = new UsersDaoImpl();
	    List<UsersModel> list = userDao.findAll();

	    for (UsersModel user : list) {
	        System.out.println(user);
	    }
	}

	@Override
	public UsersModel findByUserName(String username) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UsersModel get(String username) {
		String sql = "SELECT * FROM users WHERE username = ? ";
		try {
		conn = super.getDatabaseConnection();
		ps = conn.prepareStatement(sql);
		ps.setString(1, username);
		rs = ps.executeQuery();
		while (rs.next()) {
		UsersModel user = new UsersModel();
		user.setId(rs.getInt("ID"));
		user.setUsername(rs.getString("username"));
		user.setEmail(rs.getString("email"));
		user.setFullname(rs.getString("fullname"));
		user.setImages(rs.getString("images"));
		user.setPasswords(rs.getString("password"));
		user.setRoleid(rs.getInt("roleid"));

		return user; 
		}
		
		} catch (Exception e) {e.printStackTrace(); }
		return null;
	}
	
	

}
