package egovframework.shop.web;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import egovframework.shop.service.ApiService;
import egovframework.shop.service.CartService;
import egovframework.shop.service.CommVO;
import egovframework.shop.service.OrderVO;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.SearchVO;
import egovframework.shop.service.UserVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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
@RequestMapping("/api") 

public class ApiController {
	private static final Logger logger = LoggerFactory.getLogger(ApiController.class);

    @Resource(name = "apiService")
    private ApiService apiService;

    @PostMapping("/jiguList.do")
    public List<?> selectJiguList( 
            ModelMap model) throws Exception {
        List<?> jiguList = apiService.selectJiguList(); 

        return jiguList;
    }
    
    @PostMapping("/soonList.do")
    public List<?> selectSoonList( 
    		@RequestBody CommVO commVO,
            ModelMap model) throws Exception {
        List<?> soonList = apiService.selectSoonList(commVO); 

        return soonList;
    }
    
    @PostMapping("/registerUser.do")
    public String registerUser(@RequestBody UserVO vo) throws Exception {
    	String userId = vo.getUserId();
    	logger.info("userId@@@@@@regist@@@@@@@@>>>"+vo.toString());
    	String result =apiService.registerUser(vo);;
        return result;
    }
    
    @PostMapping("/idCheck.do")
    public String idCheck(@RequestBody UserVO vo) throws Exception {
    	String userId = vo.getUserId();
    	logger.info("userId@@@@@@idCheck@@@@@@@@>>>"+userId);
    	String check = apiService.idCheck(userId);
    	logger.info("check@@@@@@@@@@@@@@>>>"+check);
        return check;
    }
    
    
    
    
    
    
    
    
    
    
    

    @PostMapping("/upload/image.do")
    public Map<String, Object> uploadImage(@RequestParam("upload") MultipartFile file,  HttpServletRequest request) throws Exception {

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        String uploadDir = request.getServletContext().getRealPath("/photo/");
        File saveFile = new File(uploadDir + fileName);
        file.transferTo(saveFile);

        Map<String, Object> result = new HashMap<>();
        result.put("uploaded", true);
        result.put("url", "http://localhost:9931/photo/" + fileName);

        return result;
    }
    /**
     * 로그인
     * @throws Exception 
     */
    @PostMapping("/login.do")
    public ResponseEntity<?> login(@RequestBody UserVO userVO, HttpSession session) throws Exception {
//		logger.info("rhs#######################################>>"+userVO.getUserName());
//		logger.info("rhs#######################################>>"+userVO.getPassword());

        // DB에서 사용자 조회했다고 가정
    	userVO = apiService.login(userVO.getUserId(), userVO.getPassword());

        if (userVO != null) {
            //session.setAttribute("id", userVO.getUserName());
            session.setAttribute("loginUser", userVO);
            //return ResponseEntity.ok().build();
            //return ResponseEntity.ok(userVO);
            return ResponseEntity.ok(Map.of("loginUser", userVO));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    
    @PostMapping("/connectKakao.do")
    public String updateConnectKakao(@RequestBody UserVO userVO)
    throws Exception {
    	apiService.updateConnectKakao(userVO);
    	return "success";
    }
    

    @PostMapping("/orderList.do")
    public List<?> selectProductList( 
    		@RequestBody SearchVO searchVO,
            ModelMap model) throws Exception {
        logger.info(searchVO.getStartDate()+"============"+searchVO.getEndDate());
        List<?> orderList = apiService.selectOrderList(searchVO); 

        return orderList;
    }
    
    @PostMapping("/deletetOrder.do")
    public String deleteOrder(@RequestBody OrderVO vo) throws Exception {
    	String orderNo = vo.getOrderNo();
    	logger.info("orderNo@@@@@@@@@@@@@@>>>"+orderNo);
    	apiService.deleteOrder(orderNo);
        return "success";
    }
    
    @PostMapping("/userList.do")
    public List<?> selectUserList( 
    		@RequestBody UserVO userVO,
            ModelMap model) throws Exception {
        List<?> orderList = apiService.selectUserList(userVO); 

        return orderList;
    }
    

    @PostMapping("/updateUser.do")
    public String updateUser(@RequestBody UserVO vo) throws Exception {
//    	String orderNo = vo.getOrderNo();
    	logger.info("user@@@@@@@@@@@@@@>>>"+vo.toString());
    	apiService.updateUser(vo);
        return "success";
    }
    @PostMapping("/changePassword.do")
    public String changePassword(@RequestBody UserVO vo) throws Exception {
//    	String orderNo = vo.getOrderNo();
    	logger.info("user@@@@@@@@@@@@@@>>>"+vo.toString());
    	apiService.changePassword(vo);
        return "success";
    }
}