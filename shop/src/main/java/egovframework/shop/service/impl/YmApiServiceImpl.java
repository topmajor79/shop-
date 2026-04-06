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
import egovframework.shop.service.PrayVO;
import egovframework.shop.service.ProductService;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.SearchVO;
import egovframework.shop.service.UserVO;
import egovframework.shop.service.YmApiService;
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

@Service("ymApiService")
@Transactional
public class YmApiServiceImpl extends EgovAbstractServiceImpl implements YmApiService { 

	private static final Logger logger = LoggerFactory.getLogger(YmApiServiceImpl.class);

	/** ProductMapper */
//	@Resource(name = "ProductMapper")
//	private ProductMapper ProductMapper;

    @Autowired
    private YmApiMapper apiMapper;   // ⭐ Bean 주입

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
        UserVO vo =apiMapper.selectYmLogin(map);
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
		apiMapper.updateYmConnectKakao(vo);
		
	}

	@Override
	public List<?> selectJiguList() throws Exception {
		return apiMapper.selectYmJiguList();
	}

	@Override
	public List<?> selectSoonList(CommVO vo) throws Exception {
		return apiMapper.selectYmSoonList(vo);
	}

	@Override
	public String idCheck(String userId) throws Exception {
		String check = null;
		List<OrderVO> userList = apiMapper.selectYmIdCheck(userId);
		if(userList.size() >0) {
			check= "false";
		}else {
			check= "true";
		}
		return check;
	}
	

	@Override
	public String registerUser(UserVO vo) throws Exception {
		try {
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	        String encodedPassword = encoder.encode(vo.getPassword());
	        vo.setPassword(encodedPassword);
			apiMapper.insertYmUser(vo);
		}catch(Exception e) {
			return "false";
		}
		return "success";
	}

	@Override
	public List<?> selectSoonPrayList(PrayVO vo) throws Exception {
		return apiMapper.selectYmSoonPrayList(vo);
	}

	@Override
	public List<?> selectMyPrayList(PrayVO vo) throws Exception {
		return apiMapper.selectYmMyPrayList(vo);
	}

	@Override
	public void updateMyPrayWrite(PrayVO vo) throws Exception {
		 apiMapper.updateMyPrayWrite(vo);		
	}

	@Override
	public List<?> selectSoonManageList(UserVO vo) throws Exception {
		return apiMapper.selectSoonManageList(vo);
	}

	@Override
	public List<?> selectCommCodeList(CommVO vo) throws Exception {
		return apiMapper.selectCommCodeList(vo);
	}

	@Override
	public void saveSoonPray(List<PrayVO> prayList) throws Exception {
		for(PrayVO prayVO : prayList) {
			apiMapper.saveSoonPray(prayVO);
	    }
		
	}

	@Override
	public void updateSoonManage(List<UserVO> userList) throws Exception {
		for(UserVO userVO : userList) {
			apiMapper.updateSoonManage(userVO);
	    }
	}
	
}
