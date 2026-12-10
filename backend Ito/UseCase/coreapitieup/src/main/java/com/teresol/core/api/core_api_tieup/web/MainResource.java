package com.teresol.core.api.core_api_tieup.web;

/** 
 * import libraries             : 
 * java.util.List               : collection object used to return response from API Endpoint
 * javax.inject.Inject          : dependency injection used to inject tieup service
 * javax.ws.rs.GET              : To declare GET type request
 * javax.ws.rs.Path             : API path for Endpoint URL
 * javax.ws.rs.Produces         : Annotates that the method produces an output
 * javax.ws.rs.BeanParam        : used to handle query parameter
 * javax.ws.rs.core.MediaType   : type is used to return as JSON
 * javax.validation.Valid       : used to validate the properties in the DTO
*/

import com.teresol.core.api.core_api_tieup.dto.*;
import com.teresol.core.api.core_api_tieup.services.MainTransactionService;
import com.teresol.core.api.core_api_tieup.util.Utility;
import io.quarkus.security.Authenticated;
import org.jboss.logging.Logger;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;

/**
 * MainResource is the first class of TieUp service. ESM/FSM will hit any endpoint of this class via URL and that method or endpoint will execute the method which is called in that method.
 * Service Names:    MainResource.java
 * Calling Classes:  MainTieUpService.java,MainTransactionService.java,MainTieUpReportingService,MainAccountTitleService.java,MainTieUpDetailService.java,MainTieUpAgentDetailService.java, Logger,Utility
 * @author        :  Mushahid
 * @version          1.0
 * @param  url       http://localhost:8083/core-tieup-api
 * @return           return the result in the form of Dto as per required Endpoint.
 * @brief            Entry point of tieup is CORE-TieUp-API service.
 */

/**Path declaration for MainResource class*/
@Path("/core-api-restaurant/{version}")
//@Authenticated
public class MainResource{
  @Inject
  Utility utility;

  /**
   * Inject the Logger class for showing the Logs for Testing at run time or debug
   * time.
   */
  @Inject
  Logger logger;

  /**
   * Inject the MainTransactionService class for to access DataaccessapiTransaction class.
   */
  @Inject
  MainTransactionService mainTransactionService;

  //**********************************************************************************************/
  //*********************************Start Code Region: TransactionDetail - GET ************/
  //********************************************************************************************/

  /**
   * getTransactionDetail is Get Transaction Detail Microservice endpoint method which call the main Transaction service method to retrieve the data from Database.
   * @param   transactionDetailRequestDto
   * @return  List Of TransactionDetailResponseDto
   */
  /**
   * Get getTransactionDetail.
   * Declaration of Request Type and path for method
   * transactionDetailRequestDto: Holds columns & values to be retrieved from the database as string datatype
   * method calling of MainTransactionService getTransactionDetail and passing of transactionDetailRequestDto as parameters
   */
  @GET
  @Path("/tieupTransactionDetail")
  @Produces(MediaType.APPLICATION_JSON)
  public List<TransactionDetailResponseDto> getTransactionDetail(@BeanParam @Valid TransactionDetailRequestDto transactionDetailRequestDto) {
    logger.info("Inside Core Transaction Details "+transactionDetailRequestDto);
    if(!utility.nullToEmptyStr(transactionDetailRequestDto.getReferenceNo()).equals("") &&
        (utility.nullToEmptyStr(transactionDetailRequestDto.getOnlineStatus()).equals("")) &&
            utility.nullToEmptyStr(transactionDetailRequestDto.getStatusCode()).equals("") &&
            transactionDetailRequestDto.getQueryFlag() == null &&
            utility.nullToEmptyStr(transactionDetailRequestDto.getQueryCode()).equals("") ) {
      logger.info(" QUERY EXECUTED FOR DB2 AGAINST REFERENCE NO  AND  AGENT ID  ");
      return mainTransactionService.getRefNoTransactionDetail(transactionDetailRequestDto);
    }
   else{
      TransactionDetailResponseDto obj = new TransactionDetailResponseDto();
      obj.setErrorMessage("TieUp 204: Invalid Parameters");
      obj.setMboolean(true);
      List<TransactionDetailResponseDto> transactionDetailResponseDtoList = new ArrayList<>();
      transactionDetailResponseDtoList.add(obj);
      return transactionDetailResponseDtoList;
    }

  }

  //**********************************************************************************************/
  //*********************************End Code Region: TransactionDetail - GET ************/
  //********************************************************************************************/

  //**********************************************************************************************/
  //*********************************Start Code Region: Title Fetch - PUT ************/
  //********************************************************************************************/

  /**
   * fnHremitUpdateTitleFetchDetails is PUT UpdateTransactionDetails Microservice endpoint method which call the main Transaction service method to Update the data into Database.
   * @param   hremitRtpsTitleFetchUpdateRequestDto
   * @return  List Of TransactionDetailsUpdateResponseDto
   */
  /**
   * PUT UpdateTransactionDetails i.e. True / false.
   * Declaration of Request Type and path for method
   * hremitRtpsTitleFetchUpdateRequestDto: Holds columns & values to be retrieved from the database as string datatype
   * method calling of MainTransactionService UpdateTransactionDetails and passing of transactionDetailsUpdateRequestDto as parameters
   */
  @PUT
  @Path("/tieupTitleFetchDetail")
  @Produces(MediaType.APPLICATION_JSON)
  public List<HremitRtpsTitleFetchUpdateResponseDto> fnHremitUpdateTitleFetchDetails(@Valid HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto) {
    logger.info("Inside Core Update Title Fetch  Details");
    return mainTransactionService.fnHremitUpdateTitleFetchDetails(hremitRtpsTitleFetchUpdateRequestDto);
  }

  //**********************************************************************************************/
  //**********************************End Code Region:  Title Fetch - PUT**********************************/
  //********************************************************************************************/


  //**********************************************************************************************/
  //*********************************Start Code Region: Transaction Detail - POST************/
  //********************************************************************************************/

  /**
   * transactionDetail is Post transactionDetailPostRequestDto Microservice endpoint method which call the main Transaction Detail service method to insert the data into Database.
   * @param   transactionDetailPostRequestDto
   * @return  List Of TransactionDetailPostResponseDto
   */
  /**
   * POST insertTransactionDetails.
   * Declaration of Request Type and path for method
   * TransactionDetailPostRequestDto: Holds columns & values to be inserted into the database
   * method calling of mainTransactionService InsertTransactionDetails method and passing of transactionDetailPostRequestDto as parameters
   */
  @POST
  @Path("/tieupTransactionDetail")
  @Produces(MediaType.APPLICATION_JSON)
  public List<TransactionDetailPostResponseDto> insertTransactionDetails(@Valid TransactionDetailPostRequestDto transactionDetailPostRequestDto) {
    logger.info("Inside Core Transaction Details ");
    if ((transactionDetailPostRequestDto.getServiceName() != null &&  transactionDetailPostRequestDto.getDecription() != null)
     || (transactionDetailPostRequestDto.getActivity()!= null || transactionDetailPostRequestDto.getUserId()!= null))
    {
      logger.info("Request on Insertion Activity Log Detail Detail With Service Name");
      return mainTransactionService.insertRtpsActivityLogDetail(transactionDetailPostRequestDto);
    } else{
      TransactionDetailPostResponseDto obj = new TransactionDetailPostResponseDto();
      obj.setMboolean(true);
      obj.setErrorMessage("TieUp 204: Invalid Parameters");
      List<TransactionDetailPostResponseDto> transactionDetailPostResponseDtoList = new ArrayList<>();
      transactionDetailPostResponseDtoList.add(obj);
      return transactionDetailPostResponseDtoList;
    }
  }

  //**********************************************************************************************/
  //**********************************End Code Region: Transaction Detail**********************************/
  //********************************************************************************************/

  @GET
  @Path("/employeeDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<EmployeeDetailResponseDTO> getEmployeeInformation(@BeanParam EmployeeDetailRequestDTO employeeDetailRequestDTO) {
    logger.info("Inside Core Employee Details: " + employeeDetailRequestDTO);
    if(employeeDetailRequestDTO.getEmployee_id() != 0 ){
      logger.info(" QUERY EXECUTED FOR DB2 AGAINST Employee ID");
      return mainTransactionService.getEmployeeDetail(employeeDetailRequestDTO);
    }
    else{
      EmployeeDetailResponseDTO obj = new EmployeeDetailResponseDTO();
      List<EmployeeDetailResponseDTO> employeeDetailResponseDTOList = new ArrayList<>();
      employeeDetailResponseDTOList.add(obj);
      return employeeDetailResponseDTOList;
    }
  }

  @GET
  @Path("/orderDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<OrderDetailsResponseDTO> getOrderInfo(@BeanParam OrderDetailsRequestDTO orderDetailsRequestDTO) {
    logger.info("Inside Core Order Details: " + orderDetailsRequestDTO);
    if(orderDetailsRequestDTO.getToDate() != null && orderDetailsRequestDTO.getFromDate() != null) {
      logger.info(" QUERY EXECUTED FOR DB2 AGAINST TO DATE AND FROM DATE");
      return mainTransactionService.getOrderDetails(orderDetailsRequestDTO);
    } else if (orderDetailsRequestDTO.getToDate() == null && orderDetailsRequestDTO.getFromDate() == null &&
            !utility.nullToEmptyStr(orderDetailsRequestDTO.getAgentCode()).equals("")) {
      logger.info(" QUERY EXECUTED FOR DB2 AGAINST AGENT CODE");
      return mainTransactionService.getAgentOrderDetails(orderDetailsRequestDTO);
    } else{
      OrderDetailsResponseDTO obj = new OrderDetailsResponseDTO();
      obj.setErrorMessage("TieUp 204: Invalid Parameters");
      obj.setmBoolean(true);
      List<OrderDetailsResponseDTO> orderDetailsResponseDTOList = new ArrayList<>();
      orderDetailsResponseDTOList.add(obj);
      return orderDetailsResponseDTOList;
    }
  }

  @PUT
  @Path("/agentComAdv")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CommissionUpdateResDTO> updateAgentCommissionAdv(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO) {
    logger.info("Inside Core Update Agent Commission Advance.");
    return mainTransactionService.fnUpdateAgentCommAdv(commissionUpdateReqDTO);
  }

  @PUT
  @Path("/agentComm")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CommissionUpdateResDTO> updateAgentCommission(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO) {
    logger.info("Inside Core Update Agent Commission.");
    return mainTransactionService.fnUpdateAgentComm(commissionUpdateReqDTO);
  }




  @GET
  @Path("/getCustomerDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<CustomerDetailResponseDTO> getCustomerInformation(@BeanParam CustomerDetailRequestDTO customerDetailRequestDTO) {
    logger.info("Inside Core Order Details: " + customerDetailRequestDTO);
    if(customerDetailRequestDTO.getToDate() != null && customerDetailRequestDTO.getFromDate() != null) {
      logger.info(" QUERY EXECUTED FOR DB2 AGAINST TO DATE AND FROM DATE");
      return mainTransactionService.getCustomerInformation(customerDetailRequestDTO);
    } else{
      CustomerDetailResponseDTO obj = new CustomerDetailResponseDTO();
      obj.setErrorMessage("TieUp 204: Invalid Parameters");
      obj.setmBoolean(true);
      List<CustomerDetailResponseDTO> orderDetailsResponseDTOList = new ArrayList<>();
      orderDetailsResponseDTOList.add(obj);
      return orderDetailsResponseDTOList;
    }
  }
}