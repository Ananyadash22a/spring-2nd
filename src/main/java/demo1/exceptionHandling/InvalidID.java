package demo1.exceptionHandling;


public class InvalidID extends Exception{
		private String msg;

		public InvalidID(String msg) {
			this.msg = msg;
		}

		public String getMsg() {
			return msg;
		}
		
}
