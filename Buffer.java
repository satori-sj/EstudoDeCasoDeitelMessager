// Fig. 5.1: Buffer.java
// Buffer interface specifies methods to access buffer data.

public interface Buffer 
{
   public void set( int value ) throws InterruptedException; // place value into Buffer
   public int get() throws InterruptedException;             // return value from Buffer
}

/***************************************************
* Copyright 1992-2004 by Deitel & Associates, Inc. *
* and Pearson Education Inc. All Rights Reserved.  *
***************************************************/
