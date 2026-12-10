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

}

