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
package egovframework.shop.service;

import java.util.List;
import java.util.Map;

/**
 * @Class Name : EgovProductService.java
 * @Description : EgovProductService Class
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
public interface YmApiService {

	/**
	 * 로그인한다.
	 * @param vo - 수정할 정보가 담긴 ProductVO
	 * @return void형
	 * @exception Exception
	 */
	UserVO login(String id, String password) throws Exception;

	/**
	 * cart을 등록한다.
	 * @param vo - 등록할 정보가 담긴 ProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	void updateConnectKakao(UserVO vo) throws Exception;

	/**
	 * 지구 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectJiguList() throws Exception;

	/**
	 * 순 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectSoonList(CommVO vo) throws Exception;
	
	/**
	 * 사용자ID를 체크한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	String idCheck(String userId) throws Exception;

	/**
	 * 사용자를 등록한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	String registerUser(UserVO vo) throws Exception;

	/**
	 * 순 기도 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectSoonPrayList(PrayVO vo) throws Exception;
	
	/**
	 * 나의 기도 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectMyPrayList(PrayVO vo) throws Exception;
	
	/**
	 * cart을 등록한다.
	 * @param vo - 등록할 정보가 담긴 ProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	void updateMyPrayWrite(PrayVO vo) throws Exception;
	
	/**
	 * 순 관리 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectSoonManageList(UserVO vo) throws Exception;
	
	/**
	 * 공통코드 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<?> selectCommCodeList(CommVO vo) throws Exception;
	
	/**
	 * 순 기도 내용을 등록한다.
	 * @param vo - 등록할 정보가 담긴 ProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	void saveSoonPray(List<PrayVO> prayList) throws Exception;
	
	/**
	 * 순 관리 내용을 등록한다.
	 * @param vo - 등록할 정보가 담긴 ProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	void updateSoonManage(List<UserVO> userList) throws Exception;
}
