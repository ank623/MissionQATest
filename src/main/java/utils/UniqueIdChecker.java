package utils;

import java.util.HashSet;
import java.util.List;

public class UniqueIdChecker {

	  public static boolean areUserIDsUnique(List<String> userIds) {
	        HashSet<String> uniqueIds = new HashSet<>(userIds);
	        return uniqueIds.size() == userIds.size();
    }
}