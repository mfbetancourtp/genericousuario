package com.inco;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.inco.auth.crypt.ArqIncoSecurityException;
import com.inco.auth.crypt.JwtUtil;
import com.inco.auth.crypt.UserDetail;

@Component
@Profile(value = { "local", "test"})
public class TestToken implements ApplicationRunner {

	@Autowired
	private JwtUtil jwtUtil;
	

	@Override
	public void run(ApplicationArguments args) throws Exception {
		UserDetail userDetail = new UserDetail();
		List<String> profiles = new ArrayList<>();
		profiles.add("USER");
		Map<String, String> additionalData = new HashMap<>();
		additionalData.put("company", "cgi");
		additionalData.put("app", "IDENTIFICA");

		userDetail.setId(1);
		userDetail.setEmail(Optional.of("mendeza@gmail.com"));
		userDetail.setName("mario mendez");
		userDetail.setProfiles(profiles);
		userDetail.setAditionalData(Optional.of(additionalData));
		try {
			String token = jwtUtil.createToken(userDetail, "WEB", 59);
			System.out.println("Token: "+token);
		} catch (ArqIncoSecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
