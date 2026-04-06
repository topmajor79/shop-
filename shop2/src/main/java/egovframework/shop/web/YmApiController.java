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
import egovframework.shop.service.PrayVO;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.SearchVO;
import egovframework.shop.service.UserVO;
import egovframework.shop.service.YmApiService;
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
@RequestMapping("/api/ym") 

public class YmApiController {
	private static final Logger logger = LoggerFactory.getLogger(YmApiController.class);

    @Resource(name = "ymApiService")
    private YmApiService apiService;

    @PostMapping("/logout.do")
    public String logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();  // 🔥 세션 완전 제거
        }

        return "success";
    }
    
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
    	logger.info("userId@@@@@@@@@@@@@@>>>"+vo.toString());
    	String result =apiService.registerUser(vo);;
        return result;
    }
    
    @PostMapping("/idCheck.do")
    public String idCheck(@RequestBody UserVO vo) throws Exception {
    	String userId = vo.getUserId();
    	logger.info("userId@@@@@@@@@@@@@@>>>"+userId);
    	String check = apiService.idCheck(userId);
    	logger.info("check@@@@@@@@@@@@@@>>>"+check);
        return check;
    }
    
    /**
     * 로그인
     * @throws Exception 
     */
    @PostMapping("/login.do")
    public ResponseEntity<?> login(@RequestBody UserVO userVO, HttpSession session) throws Exception {
		logger.info("rhs#######################################>>"+userVO.getUserId());
		logger.info("rhs#######################################>>"+userVO.getPassword());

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
    
    @PostMapping("/soonPayList.do")
    public List<?> selectSoonPayList( 
    		@RequestBody PrayVO prayVO,
            ModelMap model) throws Exception {
        List<?> soonList = apiService.selectSoonPrayList(prayVO); 

        return soonList;
    }
    
    @PostMapping("/myPayList.do")
    public List<?> selectMyPayList( 
    		@RequestBody PrayVO prayVO,
            ModelMap model) throws Exception {
        List<?> soonList = apiService.selectMyPrayList(prayVO); 

        return soonList;
    }
    
    @PostMapping("/myPrayWrite.do")
    public String updateMyPrayWrite(@RequestBody PrayVO prayVO)
    throws Exception {
    	apiService.updateMyPrayWrite(prayVO);
    	return "success";
    }
    
    @PostMapping("/soonManageList.do")
    public List<?> selectSoonManageList( 
    		@RequestBody UserVO userVO,
            ModelMap model) throws Exception {
        List<?> soonManageList = apiService.selectSoonManageList(userVO); 
        return soonManageList;
    }
    
    @PostMapping("/commCodeList.do")
    public List<?> selectCommCodeList( 
    		@RequestBody CommVO commVO,
            ModelMap model) throws Exception {
        List<?> soonList = apiService.selectCommCodeList(commVO); 

        return soonList;
    }
    
    @PostMapping("/saveSoonPray.do")
    public String saveSoonPray(@RequestBody List<PrayVO> prayList)
    throws Exception {
            apiService.saveSoonPray(prayList);
        
        return "success";
    }
    
    @PostMapping("/updateSoonManage.do")
    public String updateSoonManage(@RequestBody List<UserVO> userList)
    throws Exception {
            apiService.updateSoonManage(userList);
        
        return "success";
    }
    
}