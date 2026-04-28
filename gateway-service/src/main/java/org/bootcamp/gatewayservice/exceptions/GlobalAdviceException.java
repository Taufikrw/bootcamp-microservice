//package org.bootcamp.gatewayservice.exceptions;
//
//import org.bootcamp.gatewayservice.dto.response.BaseResponse;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//@ControllerAdvice // annotation untuk membuat class yang bisa menangani exception secara global
//public class GlobalAdviceException {
//    @ExceptionHandler(UnauthorizedException.class)
//    public ResponseEntity<BaseResponse<Object>> handleUnauthorized(UnauthorizedException exception){
//        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                .body(BaseResponse.error(exception.getMessage(), null));
//    }
//}
