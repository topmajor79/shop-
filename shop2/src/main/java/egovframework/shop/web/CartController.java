package egovframework.shop.web;

//import org.apache.ibatis.type.TypeReference;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import egovframework.shop.service.CartService;
import egovframework.shop.service.CategoryVO;
import egovframework.shop.service.OrderVO;
import egovframework.shop.service.ProductService;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.UserVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.*;

@CrossOrigin(
	    origins = {
	        "http://localhost:8080",
	        "http://192.168.0.12:8080",
	        "https://topmajor78.mycafe24.com",
	        "https://topmajor.netlify.app"
	    },
	    allowCredentials = "true"
	)

@RestController
@RequestMapping("/api/cart")
public class CartController {
	private static final Logger logger = LoggerFactory.getLogger(CartController.class);

    @Resource(name = "cartService")
    private CartService cartService;
    
    /**
     * 상품 수정 
     */
    
    @PostMapping("/addCart.do")
    public String updateProduct(@RequestBody ProductVO productVO)
    throws Exception {
    	cartService.insertCart(productVO);
    	return "success";
    }

    @GetMapping("/cartList.do")
    public List<?> selectProductList( 
    		@ModelAttribute ProductVO productVO,
            ModelMap model) throws Exception {
        //productVO.setCategory(category);
        //logger.info("====rhs2===========>>"+ productVO.getUserId());
    	if(productVO.getUserId()== null) {
    		productVO.setUserId("top");
    	}
        List<?> productList = cartService.selectCartList(productVO);

        return productList;
    }
    
    @PostMapping("/deleteCart.do")
    public String deleteCart(@RequestBody ProductVO vo) throws Exception {
        cartService.deleteCart(vo);
        return "success";
    }
    
    // 주문 목록 조회 (POST + JSON)
    @PostMapping("/orderList.do")
    public List<?> selectOrderList(@RequestBody OrderVO orderVO) throws Exception {
        logger.info("============== POST /orderList.do 호출 ==============");
        logger.info("Orderer: {}", orderVO.getOrderer());

        List<?> productList = cartService.selectOrderList(orderVO);
        logger.info("조회 결과 개수: {}", productList.size());

        return productList;
    }
    
    @PostMapping("/orderItemList.do")
    public List<?> orderItemList(@RequestBody Map<String, Object> param)
    throws Exception {
        List<String> items = (List<String>) param.get("items");
        String userId = (String) param.get("userId");

        Map<String, Object> map = new HashMap<>();
        map.put("items", items);
        map.put("userId", userId);

        List<?> orderItemList = cartService.selectOrderItemList(map);

        return orderItemList;
    }
    
    @PostMapping("/orderCompleteList.do")
    public List<?> orderCompleteList(@RequestBody Map<String, Object> param)
    throws Exception {
    	String orderNo = (String) param.get("orderNo");
        String userId = (String) param.get("userId");

        Map<String, Object> map = new HashMap<>();
        map.put("orderNo", orderNo);
        map.put("userId", userId);

        List<?> orderItemList = cartService.selectOrderCompleteList(map);

        return orderItemList;
    }
    
    @PostMapping("/getUser.do")
    public UserVO selectUser( 
    		@RequestBody UserVO userVO,
            ModelMap model) throws Exception {
    	UserVO productList = cartService.selectUser(userVO);

        return productList;
    }
    
    @PostMapping("/insertOrder.do")
    public String insertOrder(@RequestBody OrderVO orderVO)
    throws Exception {
    	ObjectMapper mapper = new ObjectMapper();
    	logger.info("orderVo: {}", mapper.writeValueAsString(orderVO));
    	cartService.insertOrder(orderVO);
    	return "success";
    }
}
