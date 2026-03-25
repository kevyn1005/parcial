package tdse.parcial;

import org.springframework.stereotype.Service;

@Service
public class SearchService {

    public int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target)
                low = mid + 1;
        } else {
            high = mid -1;
        }
    }
    return -1
}