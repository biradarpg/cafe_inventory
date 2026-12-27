Predict for Warmup.java
  I initially predicted that the output would be 7 5.0 130, followed by Two.
  But the actual output was 7 5.0 -126, followed by Two and Three.
  Converting 130 to a byte causes overflow, and the switch statement continues to the next case because there is no break.

What is the difference between the static variable totalProducts and the instance variable name?
  The static variable totalProducts belongs to the class 
  The instance variable name belongs to each individual Product object

What does the copy constructor do, and why does changing p2.name not change p1.name?
  A copy constructor creates a new object by copying the values of an existing object's variables. 
  Changing p2.name does not affect p1.name  because both are separate objects with their own instance variables.
  
  Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?
    Java requires explicit type casting using (int) because converting a double into an int may cause data loss. 
    During conversion, the decimal part is removed without rounding, so converting 12.75 into an int gives 12.
    
