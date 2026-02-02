package com.inventory.inventory.utility;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.context.SecurityContextHolder;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.messages.UserMessage;
import com.inventory.inventory.model.User;
import jakarta.servlet.http.HttpServletResponse;

public class AppUtility {

    public static boolean isValidContactNumber(String contactNumber){
        if(contactNumber == null)
        {
            return false;
        }
        return contactNumber.matches("^[6-9]\\d{9}$");
    }

   public static LocalDateTime addTenMinute(int minutes){
        return LocalDateTime.now().plusMinutes(minutes);
   }

   public static Date firstDayOfWeek(Integer days) {
		Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        cal.add(Calendar.DAY_OF_WEEK, days);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date firstDayOfWeek = cal.getTime();
        return firstDayOfWeek;
	}

    public static Date lastDayOfMonth(Integer days) {
		int daysInMonth = LocalDate.now().lengthOfMonth();
		LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
		LocalDate lastDay = firstDay.plusDays(days);
		Date firstDateOfMonth = Date.from(firstDay.atStartOfDay(ZoneId.systemDefault()).toInstant());
		Date lastDateOfMonth = Date.from(lastDay.atStartOfDay(ZoneId.systemDefault()).toInstant());
		return lastDateOfMonth;
	}

    // public static int countOfStringInArray(String[] array, String target) {
    //     return (int) Arrays.stream(array)
    //                    .filter(s -> s.equals(target))
    //                    .count();
    // }

    public static long countOfStringInArray(List<String> list, String target) {
        return list.stream()
               .filter(s -> s.equals(target))
               .count();
    }
    
    public static boolean isToday(){
        User user = new User();
        LocalDate today = LocalDate.now(); 
		Date dbTimestamp = user.getUpdatedAt();
		LocalDate dbDate = dbTimestamp.toInstant()
                   .atZone(ZoneId.systemDefault())
                   .toLocalDate();
		boolean isToday = LocalDate.now().equals(dbDate);
        return isToday;
    }
//this method moved to send error

    // public static HttpServletResponse getStatus(HttpServletResponse response) throws JsonProcessingException, IOException{
    //     HttpServletResponse httpServletResponse = (HttpServletResponse)response;
    //     httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    //     httpServletResponse.setContentType("application/json");
    //     Map<String,Object> errorDetails = new HashMap<>();
    //     errorDetails.put("timestamp", LocalDateTime.now().toString());
    //     errorDetails.put("status", HttpServletResponse.SC_UNAUTHORIZED);
    //     errorDetails.put("error","user loggedout");
    //     errorDetails.put("message","user loggedout from the system");
    //     ObjectMapper mapper = new ObjectMapper();
    //     httpServletResponse.getWriter().write(mapper.writeValueAsString(errorDetails));
    //     return httpServletResponse;
    // }

    public static User getLoggedUser() throws Exception, NullPointerException {
    User user = new User();
    try {
      user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      if (user == null) {
         throw new RecordNotFoundException(UserMessage.INVALID_USER);
      }
      return user;
    }
   catch (NullPointerException e) {
    //   logger.error("Utility | LoggedUser | Exception occured ", e);
      throw new NullPointerException(UserMessage.INVALID_USER);
   }
   }



}
