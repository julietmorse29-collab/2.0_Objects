//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image astroPic;
	public Image background;
	public Image asterpic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	public Astronaut astro;
	//todo: made an new astronaught
	public Astronaut astro2;
	public Astronaut astro3;
	public Asteroid aster1;
	public Asteroid aster2;
	public Asteroid aster3;
	public Asteroid aster4;

	public int RandomNumber;
	public int numaster;
	 boolean crashing=false;





   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
		numaster=(int)(Math.random()*4+1);
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		astroPic = Toolkit.getDefaultToolkit().getImage("astronaut.png"); //load the picture
		background= Toolkit.getDefaultToolkit().getImage("space.jpg");
		asterpic = Toolkit.getDefaultToolkit().getImage("aster.png");
		astro = new Astronaut(10,100);
		astro2 = new Astronaut(300,10);
		astro3 = new Astronaut((int)(Math.random()*900+1),(int)(Math.random()*600+1));


		aster1 = new Asteroid((int)(Math.random()*900+1),(int)(Math.random()*600+1));
		aster2 = new Asteroid((int)(Math.random()*900+1),(int)(Math.random()*600+1));
		aster3 = new Asteroid((int)(Math.random()*900+1),(int)(Math.random()*600+1));
		aster4 = new Asteroid((int)(Math.random()*900+1),(int)(Math.random()*600+1));


		System.out.println(astro.dx);
		astro.dx=RandomNumber;





	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects
		crashing();
		crashingaster();
		astro.move();
		astro2.move();
		astro3.move();
		aster1.move();
		aster2.move();
		aster3.move();
		aster4.move();

	}
	public void crashing(){
		if(astro.hitbox.intersects(astro2.hitbox)&& astro.iscrashing==false){
			System.out.println("crash");
			astro.dx=-astro.dx;
			astro2.dx=-astro2.dx;

			astro.dy=-astro.dy;
			astro2.dy=-astro2.dy;

			astro.width=astro.width+10;
			astro.height=astro.height+10;

			astro.iscrashing=true;








		}

		if (!astro.hitbox.intersects(astro2.hitbox)){
			astro.iscrashing=false;



		}


	}//end of crashing


	public void crashingaster(){
		if(aster1.hitbox.intersects (aster2.hitbox)&& aster1.iscrashing==false){
			System.out.println("crash");
			aster1.dx=-aster1.dx;
			aster2.dx=-aster2.dx;

			aster1.dy=-aster1.dy;
			aster2.dy=-aster2.dy;


			aster1.iscrashing=true;








		}

		if (!aster1.hitbox.intersects(aster2.hitbox)){
			aster1.iscrashing=false;



		}


	}//end of crashing
	
   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);
		//dont change those two lines aboce beucase they create the plane for the image to be drawn on
      //draw the image of the astronaut
		g.drawImage(background, 0, 0,WIDTH, HEIGHT, null);

		g.drawImage(astroPic, astro.xpos, astro.ypos, astro.width, astro.height, null);
		g.drawImage(astroPic, astro2.xpos, astro2.ypos, astro2.width, astro2.height, null);
		g.drawImage(astroPic, astro3.xpos, astro3.ypos, astro2.width, astro3.height, null);

		if (numaster < 2) {
			g.drawImage(asterpic, aster1.xpos, aster1.ypos, aster1.width, aster1.height, null);
		}
		if (numaster < 3) {
			g.drawImage(asterpic, aster2.xpos, aster2.ypos, aster2.width, aster2.height, null);
		}
		if (numaster < 4) {
			g.drawImage(asterpic, aster3.xpos, aster3.ypos, aster3.width, aster3.height, null);
		}
		if (numaster < 5) {
			g.drawImage(asterpic, aster4.xpos, aster4.ypos, aster4.width, aster4.height, null);
		}






		//end coding here
		g.dispose();
		bufferStrategy.show();
	}


	public void asterbounce(){
		iscrashing=false;
		if ((aster1.hitbox.intersects(aster2.hitbox ) ||
				(aster1.hitbox.intersects(aster3.hitbox) ||
						(aster1.hitbox.intersects(aster4.hitbox)||
								(aster1.hitbox.intersects(aster4.hitbox)){
							aster1.iscrashing=true;



		}
		if ((aster2.hitbox.intersects(aster1.hitbox ) ||
				(aster2.hitbox.intersects(aster3.hitbox) ||
						(aster2.hitbox.intersects(aster4.hitbox)||
								(aster2.hitbox.intersects(aster4.hitbox)){
			aster2.iscrashing=true;



		}



		if (iscrashing=true){
			dx=-dx;
			dy=-dy;


												}



		}


	}




