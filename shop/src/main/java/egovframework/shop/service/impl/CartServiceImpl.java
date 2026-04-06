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

import egovframework.shop.service.CartService;
import egovframework.shop.service.CategoryVO;
import egovframework.shop.service.OrderItemVO;
import egovframework.shop.service.OrderVO;
import egovframework.shop.service.ProductService;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.UserVO;
import jakarta.annotation.Resource;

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

@Service("cartService")
@Transactional
public class CartServiceImpl extends EgovAbstractServiceImpl implements CartService {

	private static final Logger logger = LoggerFactory.getLogger(CartServiceImpl.class);

	/** ProductMapper */
//	@Resource(name = "ProductMapper")
//	private ProductMapper ProductMapper;

    @Autowired
    private CartMapper cattMapper;   // ⭐ Bean 주입

	/** ID Generation */
	@Resource(name = "egovIdGnrService")
	private EgovIdGnrService egovIdGnrService;

	@Override
	public void insertCart(ProductVO vo) throws Exception {
		cattMapper.insertCart(vo);
		
	}

	@Override
	public void deleteCart(ProductVO vo) throws Exception {
		cattMapper.deleteCart(vo);
	}
		

	@Override
	public List<?> selectCartList(ProductVO vo) throws Exception {
		return cattMapper.selectCartList(vo);
	}

	@Override
	public List<?> selectOrderList(OrderVO vo) throws Exception {
		return cattMapper.selectOrderList(vo);
	}

	@Override
	public List<?> selectOrderItemList(Map<String, Object> map) throws Exception {
		return cattMapper.selectOrderItemList(map);
	}

	@Override
	public List<?> selectOrderCompleteList(Map<String, Object> map) throws Exception {
		return cattMapper.selectOrderCompleteList(map);
	}
	
	@Override
	public UserVO selectUser(UserVO vo) throws Exception {
		return cattMapper.selectUser(vo);
	}
	

	@Override
	public void insertOrder(OrderVO vo) throws Exception {
		String orderNo =cattMapper.selectOrderNo();
		vo.setOrderNo(orderNo);
		cattMapper.insertOrder(vo);
		OrderItemVO itemVO = new OrderItemVO();
		itemVO.setOrderNo(vo.getOrderNo());
		
		String[] product = vo.getProductList().split("\\|");
		String[] option = vo.getOptionList().split("\\|");
		String[] quantity = vo.getQuantityList().split("\\|");
		logger.info("길이 체크 => "+product.length+  " | "+option.length+  " | "+quantity.length+  " | ");
		for(int i=0; i < product.length; i++) {
			itemVO.setProduct(product[i]);
			itemVO.setOption(option[i]);
			itemVO.setQuantity(quantity[i]);
			cattMapper.insertOrderItem(itemVO);
		}
		
	}
}
