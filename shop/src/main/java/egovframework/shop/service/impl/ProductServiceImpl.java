package egovframework.shop.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.egovframe.rte.fdl.idgnr.EgovIdGnrService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;   // ✅ 수정
import org.springframework.http.HttpMethod;    // ✅ 추가
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import egovframework.shop.service.CategoryVO;
import egovframework.shop.service.OptionVO;
import egovframework.shop.service.ProductService;
import egovframework.shop.service.ProductVO;
import egovframework.shop.service.UserVO;
import jakarta.annotation.Resource;

@Service("productService")
@Transactional
public class ProductServiceImpl extends EgovAbstractServiceImpl implements ProductService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductMapper productMapper;

    @Resource(name = "egovIdGnrService")
    private EgovIdGnrService egovIdGnrService;

    // ================= 상품 =================

    @Override
    public void insertProduct(ProductVO vo) throws Exception {
        productMapper.insertProduct(vo);
    }

    @Override
    public void updateProduct(ProductVO vo) throws Exception {
        productMapper.updateProduct(vo);
    }

    @Override
    public void deleteProduct(String productCode) throws Exception {
        productMapper.deleteProduct(productCode);
    }

    @Override
    public ProductVO selectProduct(ProductVO vo) throws Exception {
        return productMapper.selectProduct(vo);
    }

    @Override
    public List<?> selectProductList(ProductVO vo) throws Exception {
        return productMapper.selectProductList(vo);
    }

    @Override
    public int selectProductListTotCnt(ProductVO vo) {
        return productMapper.selectProductListTotCnt(vo);
    }

    @Override
    public List<CategoryVO> selectCategory() throws Exception {
        return productMapper.selectCategory();
    }

    @Override
    public void updateCategory(CategoryVO vo) throws Exception {
        productMapper.updateCategory(vo);
    }

    @Override
    public List<OptionVO> selectOptions(OptionVO vo) throws Exception {
        return productMapper.selectOptions(vo);
    }

    // ================= 일반 로그인 =================

    @Override
    public UserVO login(String id, String password) throws Exception {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("password", password);
        return productMapper.selectLogin(map);
    }

    // ================= 카카오 로그인 =================

    @Override
    public UserVO kakaoLogin(String kakaoId, String email) throws Exception {
        Map<String, Object> map = new HashMap<>();
        map.put("kakaoId", kakaoId);
        return productMapper.selectKakaoLogin(map);
    }

    // ================= 네이버 로그인 =================

    @Override
    public UserVO naverLogin(String naverId, String email) throws Exception {
        Map<String, Object> map = new HashMap<>();
        map.put("naverId", naverId);
        return productMapper.selectNaverLogin(map);
    }

    // ================= 네이버 API =================

    private final String CLIENT_ID = "uw_UOITT4pvej9YL5L5M";
    private final String CLIENT_SECRET = "S31YP79BOK"; 
    private final String REDIRECT_URI = "http://localhost:8080/naverCallBack";

    private final String TOKEN_URL = "https://nid.naver.com/oauth2.0/token";
    private final String USERINFO_URL = "https://openapi.naver.com/v1/nid/me";

    // 🔥 1. access_token 요청
    public String getAccessToken(String code) {

        RestTemplate rt = new RestTemplate();

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "authorization_code");
        params.add("client_id", CLIENT_ID);
        params.add("client_secret", CLIENT_SECRET);
        params.add("code", code);
        params.add("redirect_uri", REDIRECT_URI);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request =
                new HttpEntity<>(params, headers);

        ResponseEntity<Map> response =
                rt.postForEntity(TOKEN_URL, request, Map.class);

        Map<String, Object> body = response.getBody();

        if (body == null || body.get("access_token") == null) {
            throw new RuntimeException("네이버 access_token 발급 실패");
        }

        return (String) body.get("access_token");
    }

    // 🔥 2. 사용자 정보 조회
    public Map<String, Object> getUserInfo(String accessToken) {

        RestTemplate rt = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);

        HttpEntity<?> request = new HttpEntity<>(headers);

        ResponseEntity<Map> response = rt.exchange(
                USERINFO_URL,
                HttpMethod.GET,
                request,
                Map.class
        );

        Map<String, Object> body = response.getBody();

        if (body == null || body.get("response") == null) {
            throw new RuntimeException("네이버 사용자 정보 조회 실패");
        }

        return (Map<String, Object>) body.get("response");
    }
}