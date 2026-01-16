package com.crud.serviceImp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.model.Users;
import com.crud.repository.UsersRepository;
import com.crud.serviceI.UserService;

@Service
public class UsersImp implements UserService{

	@Autowired UsersRepository ur;

	@Override
	public List<Users> getAllData() {
		
		return (List<Users>) ur.findAll();
	}

	@Override
	public Users postData(Users u) {

		return ur.save(u);
	}

	@Override
	public Optional<Users> getsingleData(Long id) {
		
		Optional<Users> byId = ur.findById(id);
		if(byId.isPresent())
		{
			Users users = byId.get();
			return ur.findById(id);
		}
		return byId;
		
	}

	@Override
	public Users updateSingleRecord(Long id, Users u) {
	
		Optional<Users> byId = ur.findById(id);
		
		if(byId.isPresent())
		{
			Users users = byId.get();
			users.setName(u.getName());
			users.setEmail(u.getEmail());
			
			return ur.save(users);
		}
		return null;
	}

	@Override
	public void deleteSingleRecord(Long id) {
		
		ur.deleteById(id);
	}
	
	
}
