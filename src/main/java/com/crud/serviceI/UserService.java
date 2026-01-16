package com.crud.serviceI;

import java.util.List;
import java.util.Optional;

import com.crud.model.Users;

public interface UserService {

	List<Users> getAllData();

	Users postData(Users u);

	Optional<Users> getsingleData(Long id);

	Users updateSingleRecord(Long id, Users u);

	void deleteSingleRecord(Long id);

}
