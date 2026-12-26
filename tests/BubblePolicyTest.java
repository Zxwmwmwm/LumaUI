package luma.ui;
public class BubblePolicyTest {public static void main(String[] x){if(!BubblePolicy.show(0,false)||BubblePolicy.show(0,true))throw new AssertionError();for(int i=1;i<=3;i++)if(BubblePolicy.show(i,false)||BubblePolicy.show(i,true))throw new AssertionError();System.out.println("Floating button integration visibility tests passed");}}
