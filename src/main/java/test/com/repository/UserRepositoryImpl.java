package test.com.repository;

import org.springframework.stereotype.Repository;

import test.com.model.User;

@Repository
public class UserRepositoryImpl implements UserRepository {

	@Override
	public boolean save(User user) {
		
		boolean returnValue = true;
		
		return returnValue;
	}

}
