package com.eduplus.diabetes.care.common.constant;

/**
 * 应用常量定义
 */
public interface CommonConstants {

    /** 密码加密算法前缀 */
    String BCRYPT_PREFIX = "{bcrypt}";

    /** Token 请求头 */
    String AUTHORIZATION_HEADER = "Authorization";

    /** Token 前缀 */
    String TOKEN_PREFIX = "Bearer ";

    /** Token 过期时间（毫秒）= 7天 */
    long TOKEN_EXPIRATION = 7 * 24 * 60 * 60 * 1000L;

    /** 默认页码 */
    int DEFAULT_PAGE = 1;

    /** 默认每页条数 */
    int DEFAULT_SIZE = 10;

    /** 最大每页条数 */
    int MAX_SIZE = 100;
}
