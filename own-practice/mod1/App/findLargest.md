```
Int largest = null;
for ( int num : nums) {
if (largest == null) {
    current = largest;
} else {
        if (current > largest) {
            largest = current;
        }
    } 
}return largest;
```