Predict for Warmup.java <br>
  I initially predicted that the output would be 7 5.0 130, followed by Two.<br>
  But the actual output was 7 5.0 -126, followed by Two and Three.<br>
  Converting 130 to a byte causes overflow, and the switch statement continues to the next case because there is no break.

What is the difference between the static variable totalProducts and the instance variable name?<br>
  The static variable totalProducts belongs to the class <br>
  The instance variable name belongs to each individual Product object

What does the copy constructor do, and why does changing p2.name not change p1.name? <br>
  A copy constructor creates a new object by copying the values of an existing object's variables. 
  Changing p2.name does not affect p1.name  because both are separate objects with their own instance variables.
  
  Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?<br>
    Java requires explicit type casting using (int) because converting a double into an int may cause data loss. 
    During conversion, the decimal part is removed without rounding, so converting 12.75 into an int gives 12.
    
