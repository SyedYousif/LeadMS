/*! \brief This folder has the main class that has all the exported http endpoints from this service.
 *
 *
 */
package com.teresol.dataaccess.ms.dataaccess_ms_transaction.web;
/**
 * Following libraries and classes are imported in the class:
 *
 *  All the Custom Classes and Dtos imports:
 *
 * dtos.TransactionDetailRequestDto:                     TransactionDetailRequestDto contains all the request parameters to perform the transactionDetail,ResponseCodeTransactionDetail,ResponseCodeTransaction and transactionDetailGeneric endpoint. It is passed as the parameter in getTransactionDetail,getRefNoTransactionDetailQry,getResponseCodeTD and getTransactionDetailGeneric method which further passes it to MainTransactionService method.
 * dtos.TransactionDetailResponseDto:                    TransactionDetailResponseDto contains all the response parameters which will be returned as result of the transactionDetail,ResponseCodeTransactionDetail,ResponseCodeTransaction and transactionDetailGeneric endpoint respectively. It is the return type of that getTransactionDetail,getRefNoTransactionDetailQry,getResponseCodeTD and getTransactionDetailGeneric method.
 * dtos.TransactionDetailsUpdateRequestDto:              TransactionDetailsUpdateRequestDto contains all the request parameters to perform the UpdateTransactionDetails endpoint. It is passed as the parameter in UpdateTransactionDetails method which further passes it to MainTransactionService method.
 * dtos.TransactionDetailsUpdateResponseDto:             TransactionDetailsUpdateResponseDto contains all the response parameters which will be returned as result of the UpdateTransactionDetails endpoint. It is the return type of that UpdateTransactionDetails method.
 * dtos.TransactionDetailPostRequestDto:                  TransactionDetailPostRequestDto contains all the request parameters to perform the transactionDetail,insertRtpsActivityLogDetail endpoint. It is passed as the parameter in InsertTransactionDetails, insertRtpsActivityLogDetail method which further passes it to MainTransactionService method.
 * dtos.TransactionDetailPostResponseDto:                 TransactionDetailPostResponseDto contains all the response parameters which will be returned as result of the transactionDetail,insertRtpsActivityLogDetail endpoint. It is the return type of that InsertTransactionDetails, insertRtpsActivityLogDetail method.
 * dataaccess.tieUp.services.MainTransactionService:     MainTransactionService is used to call the TransactionQueries class methods.

 * All the built-in classes imports :
 *
 * reflect.InvocationTargetException     It is used when the exception isthrown by an invoked method or constructor
 * sql.SQLException:                     It is used when method throws SQL Exception.
 * java.util.List                        List of Dtos is returned so List is imported.
 * javax.inject.Inject:                  Inject is used to inject the Logger and MainTieUpService classes to perform the functionality of these classes.
 * javax.ws.rs.Path:                     Path is used to declare the path of service and Endpoint.
 * javax.ws.rs.Produces:                 Annotates that the method produces an output
 * javax.ws.rs.core.MediaType:           Describes the type of output
 * org.jboss.logging.Logger:             It is used to generate the logs for testing or debugging purpose.
 * javax.ws.rs.GET                       Define the HTTP GET request.
 * javax.ws.rs.POST                      Define the HTTP POST request.
 * javax.ws.rs.PUT                       Define the HTTP PUT request.
 * javax.ws.rs.BeanParam                 BeamParam is used to get all the query params in the form of one class.
 */

import java.lang.reflect.InvocationTargetException;
import java.security.InvalidParameterException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Utility;
import org.jboss.logging.Logger;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.*;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.services.MainTransactionService;


/**
* This is main Class for calling TransactionDA with separate input and output parts of the query
* Service Names:    MainTransactionService.java
* Calling Classes:  MainTransactionService.java, Logger
* @author           Mushahid, Minhaj, Wali, Rahool, Sundus
* @version          1.0
* @param  url       http://localhost:8082/transaction
* @return           return the result in the form of Dto as per requested Endpoint.
* @brief            Entry Point of Transaction Detail dataaccess microservice.
*/

/**Path declaration for method*/
@SuppressWarnings("CallToPrintStackTrace")
@Path("/transaction")
public class MainResource {

  /**
   * Injection and declaration of Logger object
   */
  @Inject
  Logger logger;

  /**
   * MainTransactionService class is imported to call the getTransactionDetail method which retrieves the data from database.
   */
  @Inject
  MainTransactionService mainTransactionService;

  @Inject
  Utility utility;

  //**********************************************************************************************/
  //*********************************Start Code Region: TransactionDetail - GET ************/
  //********************************************************************************************/

  /**
   * getRefNoTransactionDetailQry is Transaction Microservice endpoint method which call the main service method to retrieve the data from Database.
   *
   * @param transactionDetailRequestDto
   * @return List of TransactionDetailResponseDto
   */

  @GET
  @Path("/da_tieupTransactionRespCode")
  @Produces(MediaType.APPLICATION_JSON)
  public List<TransactionDetailResponseDto> getRefNoTransactionDetailQry(@BeanParam TransactionDetailRequestDto transactionDetailRequestDto)
          throws SQLException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {
    try {
      logger.info("Request on transaction dataaccess with request dto as : "+transactionDetailRequestDto);
      return mainTransactionService.getRefNoTransactionDetail(transactionDetailRequestDto);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("Exception ResponseCodeTransactionDetail Get Request");
      List<TransactionDetailResponseDto> transactionDetailResponseDtos = new ArrayList<>();
      TransactionDetailResponseDto dtos = new TransactionDetailResponseDto();
      dtos.setMboolean(true);
      dtos.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      transactionDetailResponseDtos.add(dtos);
      return transactionDetailResponseDtos;
    }
  }

  //**********************************************************************************************/
  //*********************************Start Code Region: TieUp Title Fetch - PUT ************/
  //********************************************************************************************/

  /**
   * updateTitleFetch is Transaction Microservice endpoint method which call the fnUpdateTitleFetch method to update the data into Database.
   *
   * @param hremitRtpsTitleFetchUpdateRequestDto
   * @return List of HremitRtpsTitleFetchUpdateResponseDto
   */
  @PUT
  @Path("/da_tieupTitleFetch")
  @Produces(MediaType.APPLICATION_JSON)
  public List<HremitRtpsTitleFetchUpdateResponseDto> updateTitleFetch( @Valid  HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto)
          throws IllegalArgumentException, SQLException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {
    try {
      logger.info(hremitRtpsTitleFetchUpdateRequestDto);
      return mainTransactionService.fnUpdateTitleFetch(hremitRtpsTitleFetchUpdateRequestDto);
    } catch (Exception e) {
      logger.info("Request on updateTitleFetch dataaccess with request dto as : "+ hremitRtpsTitleFetchUpdateRequestDto);
      e.printStackTrace();
      List<HremitRtpsTitleFetchUpdateResponseDto> hremitRtpsTitleFetchUpdateResponseDto = new ArrayList<>();
      HremitRtpsTitleFetchUpdateResponseDto dtos = new HremitRtpsTitleFetchUpdateResponseDto();
      dtos.setmBoolean(true);
      dtos.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      hremitRtpsTitleFetchUpdateResponseDto.add(dtos);
      return hremitRtpsTitleFetchUpdateResponseDto;
    }
  }

  //**********************************************************************************************/
  //*********************************End Code Region: TieUp Title Fetch - PUT ************/
  //********************************************************************************************/

  /**
   * insertRtpsActivityLogDetail is Transaction Microservice endpoint method which call the main service method to insert the data into Database.
   *
   * @param transactionDetailPostRequestDto
   * @return List of Response_code TransactionDetailPostResponseDto
   */
  @POST
  @Path("/da_tieupActivityLogDetail")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public List<TransactionDetailPostResponseDto> insertRtpsActivityLogDetail(TransactionDetailPostRequestDto transactionDetailPostRequestDto)
          throws SQLException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {
    try {
      logger.info("Request on transaction dataaccess with request dto as : "+transactionDetailPostRequestDto);

      return mainTransactionService.insertRtpsActivityLogDetail(transactionDetailPostRequestDto);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("Exception insertRtpsActivityLogDetail INSERT Request");

      List<TransactionDetailPostResponseDto> transactionDetailPostResponseDto = new ArrayList<>();
      TransactionDetailPostResponseDto dtos = new TransactionDetailPostResponseDto();
      dtos.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      dtos.setMboolean(true);
      transactionDetailPostResponseDto.add(dtos);
      return transactionDetailPostResponseDto;
    }
  }

  @POST
  @Path("/da_insertEmpDetail")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public List<empdetpostresDTO> insertEmployeeData(empdetpostreqDTO empdetpostreqDto)
          throws SQLException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {
    try {
      logger.info("Request on employee dataaccess with request dto as : "+empdetpostreqDto);

      return mainTransactionService.insertEmployeeData(empdetpostreqDto);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("Exception insertEmployeeData INSERT Request");

      List<empdetpostresDTO> empdetpostresDto = new ArrayList<>();
      empdetpostresDTO dtos = new empdetpostresDTO();
      //dtos.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      //dtos.setMboolean(true);
      empdetpostresDto.add(dtos);
      return empdetpostresDto;
    }
  }

  @GET
  @Path("/da_getCustomerDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CustomerDetailResponseDTO> getCustomerInformation(@Valid @BeanParam CustomerDetailRequestDTO customerDetailRequestDTO) {
    try {
      logger.info("Endpoint 'getOrderDetails' was accessed to retrieve order details.");
      return mainTransactionService.getCustomerInformation(customerDetailRequestDTO);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("An exception occurred while processing the 'getOrderDetails' endpoint: " + e.getMessage());

      List<CustomerDetailResponseDTO> customerDetailResponseDTOS = new ArrayList<>();
      CustomerDetailResponseDTO dto = new CustomerDetailResponseDTO();
      dto.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      dto.setmBoolean(true);
      customerDetailResponseDTOS.add(dto);
      return customerDetailResponseDTOS;
    }
  }

  @GET
  @Path("/da_getEmployeeDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<empdetresDTO> getEmployeeInformation(@Valid @BeanParam EmployeeDetailRequestDTO EmployeeDetailRequestDTO) {
    try {
      logger.info("Endpoint 'getEmployeeDetails' was accessed to retrieve employee details.");
      return mainTransactionService.getEmployeeInformation(EmployeeDetailRequestDTO);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("An exception occurred while processing the 'getEmployeeDetails' endpoint: " + e.getMessage());

      List<empdetresDTO> EmployeeDetailResponseDTOS = new ArrayList<>();
      empdetresDTO dto = new empdetresDTO();
      EmployeeDetailResponseDTOS.add(dto);
      return EmployeeDetailResponseDTOS;
    }
  }
  //**********************************************************************************************/
  //*********************************Start Code Region: TransactionDetail - POST ************/
  //********************************************************************************************/

  @GET
  @Path("/da_getOrderDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<OrderDetailsResponseDTO> fetchOrderInformation(@Valid @BeanParam OrderDetailsRequestDTO orderDetailsRequestDTO) {
    try {
      logger.info("Endpoint 'getOrderDetails' was accessed to retrieve order details.");
      return mainTransactionService.getOrderInformation(orderDetailsRequestDTO);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("An exception occurred while processing the 'getOrderDetails' endpoint: " + e.getMessage());

      List<OrderDetailsResponseDTO> orderDetailsResponseDTOS = new ArrayList<>();
      OrderDetailsResponseDTO dto = new OrderDetailsResponseDTO();
      dto.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      dto.setmBoolean(true);
      orderDetailsResponseDTOS.add(dto);
      return orderDetailsResponseDTOS;
    }
  }

  @PUT
  @Path("/da_updateAgentComAdv")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CommissionUpdateResDTO> updateComAdv(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO) {
    // TODO
    try {
      logger.info("Endpoint 'da_updateAgentComAdv' accessed to adjust commission for high advance orders.");
      return mainTransactionService.updateCommAdv(commissionUpdateReqDTO);
    } catch (Exception e) {
      logger.info("Exception in 'updateComAdv' endpoint.");
      e.printStackTrace();
      List<CommissionUpdateResDTO> commissionUpdateResDTOS = new ArrayList<>();
      CommissionUpdateResDTO dto = new CommissionUpdateResDTO();
      dto.setmBoolean(true);
      dto.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      commissionUpdateResDTOS.add(dto);
      return commissionUpdateResDTOS;
    }
  }

  @GET
  @Path("/da_getAgentOrdersDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<OrderDetailsResponseDTO> fetchAgentOrderDetails(@BeanParam OrderDetailsRequestDTO orderDetailsRequestDTO) {
    logger.info("Fetch");
    try {
      logger.info("Endpoint 'da_getAgentOrdersDetails' accessed to fetch orders with details for a specific agent.");
      return mainTransactionService.getAgentOrderInformation(orderDetailsRequestDTO);
    } catch (Exception e) {
      e.printStackTrace();
      logger.info("Exception in 'da_getAgentOrdersDetails' endpoint.");

      List<OrderDetailsResponseDTO> orderDetailsResponseDTOS = new ArrayList<>();
      OrderDetailsResponseDTO dto = new OrderDetailsResponseDTO();
      dto.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      dto.setmBoolean(true);
      orderDetailsResponseDTOS.add(dto);
      return orderDetailsResponseDTOS;
    }
  }

  @PUT
  @Path("/da_updateAgentComm")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CommissionUpdateResDTO> updateAgentComm(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO) {
    // TODO
    logger.info("Commission: " + commissionUpdateReqDTO.getCommission() + " | Agent Code: " + commissionUpdateReqDTO.getAgentCode());
    try {
      logger.info("Endpoint 'da_updateAgentComm' accessed to modify commission for a specific agent.");
      return mainTransactionService.updateAgentComDetails(commissionUpdateReqDTO);
    } catch (Exception e) {
      logger.info("Exception in 'updateAgentComm' endpoint.");
      e.printStackTrace();
      List<CommissionUpdateResDTO> commissionUpdateResDTOS = new ArrayList<>();
      CommissionUpdateResDTO dto = new CommissionUpdateResDTO();
      dto.setmBoolean(true);
      dto.setErrorMessage(utility.ExceptionErrors(e.getMessage()));
      commissionUpdateResDTOS.add(dto);
      return commissionUpdateResDTOS;
    }
  }
}
