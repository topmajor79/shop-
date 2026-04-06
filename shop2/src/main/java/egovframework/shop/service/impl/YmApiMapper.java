/*
 * Copyright 2011 MOPAS(Ministry of Public Administration and Security).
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

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.mapper.EgovMapper;

import egovframework.shop.service.CategoryVO;
import egovframework.shop.service.CommVO;
import egovframework.shop.service.OrderItemVO;
import egovframework.shop.service.OrderVO;
import egovframework.shop.service.PrayVO;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.SearchVO;
import egovframework.shop.service.UserVO;

/**
 * Product에 관한 데이터처리 매퍼 클래스
 *
 * @author  표준프레임워크센터
 * @since 2014.01.24
 * @version 1.0
 * @see <pre>
 *  == 개정이력(Modification Information) ==
 *
 *          수정일          수정자           수정내용
 *  ----------------    ------------    ---------------------------
 *   2014.01.24        표준프레임워크센터          최초 생성
 *
 * </pre>
 */
@EgovMapper("YmApiMapper")
public interface YmApiMapper {
	
	/**
	 * 로그인 한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 글 총 갯수
	 * @exception
	 */  
    UserVO selectYmLogin(Map map);

	/**
	 * Cart을 등록한다.
	 * @param vo - 등록할 정보가 담긴 ProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	void updateYmConnectKakao(UserVO vo) throws Exception;
		
	/**
	 * 지구 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectYmJiguList() throws Exception;
	
	/**
	 * 순 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectYmSoonList(CommVO vo) throws Exception;
	
	/**
	 * ID을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectYmIdCheck(String userId) throws Exception;
	

	/**
	 * 사용자를 입력한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	int insertYmUser(UserVO vo) throws Exception;

	/**
	 * 순 기도 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectYmSoonPrayList(PrayVO vo) throws Exception;

	/**
	 * 나의 기도 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectYmMyPrayList(PrayVO vo) throws Exception;
	
	/**
	 * 나의 기도를 요청한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	int updateMyPrayWrite(PrayVO vo) throws Exception;

	/**
	 * 순 관리 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectSoonManageList(UserVO vo) throws Exception;

	/**
	 * 공통코드 목록을 조회한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	List<OrderVO> selectCommCodeList(CommVO vo) throws Exception;
	
	/**
	 * 순 기도 내용을 작성한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	int saveSoonPray(PrayVO vo) throws Exception;
	
	/**
	 * 순 기도 내용을 작성한다.
	 * @param vo - 조회할 정보가 담긴 VO
	 * @return 주문 목록
	 * @exception Exception
	 */
	int updateSoonManage(UserVO vo) throws Exception;
}