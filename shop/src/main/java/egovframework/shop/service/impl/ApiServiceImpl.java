/*
 * Copyright 2008-2009 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package egovframework.shop.service.impl;

import java.util.HashMap;

import java.util.List;
import java.util.Locale.Category;
import java.util.Map;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.egovframe.rte.fdl.idgnr.EgovIdGnrService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import egovframework.shop.service.ApiService;
import egovframework.shop.service.CartService;
import egovframework.shop.service.CategoryVO;
import egovframework.shop.service.CommVO;
import egovframework.shop.service.OrderItemVO;
import egovframework.shop.service.OrderVO;
import egovframework.shop.service.ProductService;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.SearchVO;
import egovframework.shop.service.UserVO;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; 

/**
 * @Class Name : EgovProductServiceImpl.java
 * @Description : Product Business Implement Class
 * @Modification Information
 * @
 * @  수정일      수정자              수정내용
 * @ ---------   ---------   -------------------------------
 * @ 2009.03.16           최초생성
 *
 * @author 개발프레임웍크 실행환경 개발팀
 * @since 2009. 03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by MOPAS All right reserved.
 */

@Service("apiService")
@Transactional
public class ApiServiceImpl extends EgovAbstractServiceImpl implements ApiService {

	private static final Logger logger = LoggerFactory.getLogger(ApiServiceImpl.class);

	/** ProductMapper */
//	@Resource(name = "ProductMapper")
//	private ProductMapper ProductMapper;

    @Autowired
    private ApiMapper apiMapper;   // ⭐ Bean 주입

	/** ID Generation */
	@Resource(name = "egovIdGnrService")
	private EgovIdGnrService egovIdGnrService;
	

	@Override
	public UserVO login(String id, String password) throws Exception {
		 Map<String, Object> map = new HashMap<>();
		// 비밀번호 해시화
	    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(password);
        map.put("id", id);
        map.put("password", encodedPassword);
        UserVO vo =apiMapper.selectLogin(map);
        if (encoder.matches(password, vo.getPassword())) {
        	logger.info("=============>> 로그인 성공");
        }else {
        	vo =null;
        	logger.info("=============>> 로그인 실패");
        }
        return vo;
	}

	@Override
	public void updateConnectKakao(UserVO vo) throws Exception {
		apiMapper.updateConnectKakao(vo);
		
	}

	@Override
	public List<?> selectJiguList() throws Exception {
		return apiMapper.selectJiguList();
	}

	@Override
	public List<?> selectSoonList(CommVO vo) throws Exception {
		return apiMapper.selectSoonList(vo);
	}

	@Override
	public String idCheck(String userId) throws Exception {
		String check = null;
		List<OrderVO> userList = apiMapper.selectIdCheck(userId);
		if(userList.size() >0) {
			check= "false";
		}else {
			check= "true";
		}
		return check;
	}
	
	
	
	
	
	
	
	
	
	

	@Override
	public List<?> selectOrderList(SearchVO vo) throws Exception {
		List<OrderItemVO> itemList;
		List<OrderVO> orderList = apiMapper.selectOrderList(vo);
		for(int i =0; i < orderList.size(); i++) {
			itemList = apiMapper.selectOrderItemList(orderList.get(i).getOrderNo());
			orderList.get(i).setOrderItem(itemList);
		}
		return orderList;
	}

	@Override
	public String deleteOrder(String orderNo) throws Exception {
		apiMapper.deleteOrder(orderNo);
		return "success";
	}

	@Override
	public List<?> selectUserList(UserVO vo) throws Exception {
		List<OrderVO> userList = apiMapper.selectUserList(vo);
		return userList;
	}


	@Override
	public String registerUser(UserVO vo) throws Exception {
		try {
			// 비밀번호 해시화
		    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			 vo.setPassword(passwordEncoder.encode(vo.getPassword()));
			apiMapper.insertUser(vo);
		}catch(Exception e) {
			return "false";
		}
		return "success";
	}

	@Override
	public String updateUser(UserVO vo) throws Exception {
		try {
			apiMapper.updateUser(vo);
		}catch(Exception e) {
			return "false";
		}
		return "success";
	}

	@Override
	public String changePassword(UserVO vo) throws Exception {
		try {
			// 비밀번호 해시화
		    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	        String encodedPassword = encoder.encode(vo.getPassword());
	        vo.setPassword(encodedPassword);
			apiMapper.changePassword(vo);
		}catch(Exception e) {
			return "false";
		}
		return "success";
	}

}
