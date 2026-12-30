import junker.akiba.cblib.CbFormat;
import junker.akiba.cblib.CbNumber;
import junker.akiba.cblib.CbNumeric;
import junker.akiba.cblib.CbString;

public class JavaCobolDisplay {

	public static void main(String[] args) {
		CbString string1 = new CbString(new CbFormat("X(7)"), "ABCD");
		System.out.println("string1.toString() = " + string1.toString());
		string1.set("1234567890");
		System.out.println("string1.toString() = " + string1.toString());
		CbString string2 = new CbString(new CbFormat("X(7)"));
		System.out.println("string2.toString() = " + string2.toString());

		System.out.println("CobolTest0004");

		CbFormat format = new CbFormat("S9(32)");
		format.dump();
		CbNumeric numeric1 = new CbNumeric();
		CbNumeric numeric2 = new CbNumeric();
		CbNumeric numeric3 = new CbNumeric();
		numeric1.load("1234");
		System.out.println("format S9(32) = " + format.dataString(numeric1));
		format = new CbFormat("S9(8)");
		numeric1.load("12345678");
		System.out.println("format S9(8) = " + format.dataString(numeric1));
		numeric1.load("123456789");
		System.out.println("format S9(8) = " + format.dataString(numeric1));
//		format = new CbFormat("SZ(8)");
//		numeric1.load("1234");
//		System.out.println("format SZ(8) = " + format.dataString(numeric1));
		format = new CbFormat("-(8)9");
		numeric1.load("-1234");
		System.out.println("format -(8)9 = " + format.dataString(numeric1));

		format = new CbFormat("--------9");
		numeric1.load("-1234");
		System.out.println("format --------9 = " + format.dataString(numeric1));

		numeric1.load("-123");
		numeric2.load("50");
		numeric3 = CbNumeric.subtract(numeric1, numeric2);
		
		format = new CbFormat("S9(4)");
		System.out.println("format S9(4) = " + format.dataString(numeric3));
		format = new CbFormat("-9(4)");
		System.out.println("format -9(4) = " + format.dataString(numeric3));
		format = new CbFormat("----9");
		System.out.println("format ----9 = " + format.dataString(numeric3));
		format = new CbFormat("9(4)-");
		System.out.println("format 9(4)- = " + format.dataString(numeric3));
		
		numeric1.load("+123");
		numeric2.load("-50");
		numeric3 = CbNumeric.subtract(numeric1, numeric2);
		
		format = new CbFormat("S9(4)");
		System.out.println("format S9(4) = " + format.dataString(numeric3));
		format = new CbFormat("+9(4)");
		System.out.println("format +9(4) = " + format.dataString(numeric3));
		format = new CbFormat("++++9");
		System.out.println("format ++++9 = " + format.dataString(numeric3));
		format = new CbFormat("9(4)+");
		System.out.println("format 9(4)+ = " + format.dataString(numeric3));
				
		numeric3.load("12");
		format = new CbFormat("$$$9");
		System.out.println("format $$$9 = " + format.dataString(numeric3));

		numeric3.load("123");
		format = new CbFormat("$$$9");
		System.out.println("format $$$9 = " + format.dataString(numeric3));

		numeric3.load("1234");
		format = new CbFormat("$$$9");
		System.out.println("format $$$9 = " + format.dataString(numeric3));

	
		numeric3.load("123.45");
		format = new CbFormat("S9(3)V9(2)");
		System.out.println("format S9(3)V9(2) = " + format.dataString(numeric3));
		format = new CbFormat("+9(3).9(2)");
		System.out.println("format +9(3).9(2) = " + format.dataString(numeric3));
		
		
		numeric3.load("1234");
		format = new CbFormat("$$,$$9");
		System.out.println("format $$,$$9 = " + format.dataString(numeric3));
		numeric3.load("123");
		format = new CbFormat("$$,$$9");
		System.out.println("format $$,$$9 = " + format.dataString(numeric3));
		
		CbNumber numberA, numberB, numberC;
		numberA = new CbNumber(new CbFormat("S9(32)"));
		numberB = new CbNumber(new CbFormat("S9(32)"));
		numberC = new CbNumber(new CbFormat("S9(32)"));
		numberA.numeric.load("1234");
		numberB.numeric.load("123");
		numberC.numeric = (numberA.numeric.add(numberB.numeric));
		System.out.println("A+B = " + numberC.toString());

		numberA.numeric.load("1234");
		numberB.numeric.load("123");
		numberC.numeric = (numberA.numeric.sub(numberB.numeric));
		System.out.println("A-B = " + numberC.toString());

		numberA.numeric.load("1234");
		numberB.numeric.load("123");
		numberC.numeric = (numberA.numeric.mul(numberB.numeric));
		System.out.println("A*B = " + numberC.toString());

		numberA.numeric.load("1230");
		numberB.numeric.load("123");
		numberC = new CbNumber(new CbFormat("S9(16)V9(16)"));
		numberC.numeric = (numberA.numeric.div(numberB.numeric));
		System.out.println("A/B = " + numberC.toString());

		numberA.numeric.load("123");
		numberB.numeric.load("5");
		numberC.numeric = (numberA.numeric.pow(numberB.numeric));
		System.out.println("A^B = " + numberC.toString());

		numberA.numeric.load("1234");
		numberB.numeric.load("123");
		numberC = new CbNumber(new CbFormat("S9(16)V9(8)"));
		numberC.numeric = (numberA.numeric.div(numberB.numeric));
		System.out.println("A/B = " + numberC.toString());

		numberA.numeric = new CbNumeric("1234");
		numberB.numeric = new CbNumeric("123");
		numberC = new CbNumber(new CbFormat("S9(16)V9(16)"));
		numberC.numeric = (numberA.numeric.div(numberB.numeric));
		System.out.println("A/B = " + numberC.toString());
		
		numberA.numeric = new CbNumeric(123);
		numberB.numeric = new CbNumeric(5.2);
		numberC.numeric = (numberA.numeric.pow(numberB.numeric));
		System.out.println("A^B = " + numberC.toString());

		numberA.numeric.load("1");
		numberB.numeric.load("3");
		numberC = new CbNumber(new CbFormat("S9(16)V9(16)"));
		numberC.numeric = (numberA.numeric.div(numberB.numeric));
		System.out.println("A/B = " + numberC.toString());
	
		CbNumber	var_M1 = new CbNumber(new CbFormat("-----9"));
		CbNumber	var_M2 = new CbNumber(new CbFormat("ZZZZZ9"));
		CbNumber	var_M3 = new CbNumber(new CbFormat("--,--9"));
		var_M1.numeric.load(new CbNumeric("2345").toString());
		var_M2.numeric.load(new CbNumeric("2345").toString());
		var_M3.numeric.load(new CbNumeric("2345").toString());
		System.out.println("20 M1 M2 M3: " + var_M1.toString() + var_M2.toString() + var_M3.toString());
		
	}

}
