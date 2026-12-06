import java.util.concurrent.Semaphore;

public class BufferSemaforo implements Buffer
{
   private final Semaphore valueProduced = new Semaphore( 0 );//MAIS DETALHES NO DOCUMENTO EM ANEXO
   private final Semaphore valueConsumed = new Semaphore( 1 );
   private int sharedValue;

   @Override
   public void set( int value ) throws InterruptedException // INTERROMPE A EXECUÇÃO SE A THREAD FOR INTERROMPIDA
   {
      valueConsumed.acquire();
      sharedValue = value;

      System.err.println( Thread.currentThread().getName() +
         " writes " + value );

      valueProduced.release();
   }

   @Override
   public int get() throws InterruptedException
   {
      valueProduced.acquire();
      int value = sharedValue;

      System.err.println( Thread.currentThread().getName() +
         " reads " + value );

      valueConsumed.release();
      return value;
   }
}
