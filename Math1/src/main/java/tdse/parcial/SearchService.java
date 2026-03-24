package tdse.parcial;

import org.springframework.stereotype.Service;

@Service
public class SearchService {

    public int binarySearch(int[] arr, int target) throws MathException {
        if (arr == null, arr.length == 0) {
            throw new MathException("La lista no debe estar vacia");
        }
        int low = 0;
        int high = arr.length -1;
        while (low <= high) {

        }
    }
}