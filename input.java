import java.util.Scanner;

class input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("External length: ");
        int l=sc.nextInt();
        System.out.print("External width: ");
        int w=sc.nextInt();
        System.out.print("External Height: ");
        int h=sc.nextInt();
        System.out.print("PUF Panel Thickness: ");
        int thk=sc.nextInt();
        System.out.print("Floor sab thickness: ");
        int fsthk=sc.nextInt();
        System.out.print("Chequered Plate thickness: ");
        int cpthk=sc.nextInt();
        System.out.print("Concrete thickness: ");
        int cthk=sc.nextInt();
        System.out.print("No. Of Partition Wall: ");
        int n=sc.nextInt();

        //Internal Dimensions
        int il=l-(2*thk);
        int iw=w-(2*thk);
        int ih=0;
        if(cpthk!=0){
            ih=h-thk-fsthk-cpthk;
        }else if(cthk!=0){
            ih=h-thk-fsthk-cthk;
        }
        System.out.println("Internal Length: "+il);
        System.out.println("Internal Width: "+iw);
        System.out.println("Internal Height: " +ih);
        

        //Inner Flashing
        int innerl=(il-n*thk)*2;
        int innerw=iw*(2+2*n);
        int innerh=ih*(4+4*n);
        int innerflashing=innerl+innerw+innerh;
        // System.out.println("Inner Flashing length is: "+innerl);
        // System.out.println("Inner Flashing Width is: "+innerw);
        // System.out.println("Inner Flashing Height is: "+innerh);
        System.out.println("Total Inner Flashing: "+innerflashing);

        //Channel flashing
        int totall=n*innerl;
        System.out.println("Total Channel Flashing Length: "+totall);

        //outer flashing
        int el=2*l;
        int ew=2*w;
        int eh=4*h;
        int outerflashing=el+ew+eh;
        // System.out.println("Outer Flashing length is: "+el);
        // System.out.println("Outer Flashing Width is: "+ew);
        // System.out.println("Outer Flashing Height is: "+eh);
        System.out.println("Total Outer Flashing is: "+outerflashing);

        //channel flashing 
        int cl=2*el;
        int cw=2*ew;
        // System.out.println("Channel Flashing External length is: "+cl);
        // System.out.println("Channel Flashing External Width is: "+cw);
        int totalchannel=cl+cw;
        System.out.println("Total Channel:"+totalchannel);
        
        System.out.print("Number of Cutouts: ");
        int cutouts=sc.nextInt();

        //to calculate puf panels required

        // a.calculations for BOM
        int cpuf=2*l*h+2*w*h+l*w;
        int fslab=l*w;
        int partitonwall=n*l*h;
        System.out.println("PUF Panels for Common Puf are: "+cpuf);
        System.out.println("PUF Panels for floor slab are: "+fslab);
        System.out.println("PUF Panels for Partition wall are: "+partitonwall);

        System.out.println("PUF Panel Width is: ");
        int pufpanelwidth=sc.nextInt();
        
        // b.for material issue 
        double puflandroof=l/pufpanelwidth;
        
        double pufwidth=w/pufpanelwidth;
        
        double basepuf=l/pufpanelwidth;

        double pufpartitionwall=n*(innerl/pufpanelwidth);

      
        double totalpufl=3*puflandroof;
        double totalpufw=2*pufwidth;
        System.out.println("PUF Panel for Length and Roof are: "+Math.round(puflandroof));
        System.out.println("PUF Panel for Width are: "+Math.round(pufwidth));
        System.out.println("PUF Panel for Base are: "+Math.round(basepuf));
        System.out.println("PUF Panel for Partition Wall are: "+Math.round(pufpartitionwall));
        System.out.println("Total Number of PUf for Length and Roof are: "+totalpufl);
        System.out.println("Total Number of PUF Panel for Width are: "+totalpufw);
    }
}
