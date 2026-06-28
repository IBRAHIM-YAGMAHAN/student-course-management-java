package odev;																					//ibrahim omer yagmahan
import java.util.InputMismatchException; 													   // 22100011011 - 30.10.2024
import java.util.Scanner;																				   

public class AnaSayfa {
	public static int how_many_std_there =0; // ayni sinifi tekrar basmamak icin forda kulanacaz
	public static int how_many_teo_there =0; // benzer sekilde ayni crediye sahip dersleri ayni yerde basmak icin
	public static int how_many_pra_there =0; // kullandik.
	public static Scanner scanner = new Scanner(System.in); // butun fonksiyonlarda kulanmak icin golabal olarak tanimladik.
	
	public static void main(String[] args) {
		System.out.print("How many departmen do you want: ");
		int DepartmenNum = get_num();
		Bolum[] departmen = new Bolum[DepartmenNum];
		
		//bolumu olusturduk icini dolduracaz
		for (int i=0; i<DepartmenNum; i++)
		{
			//departmanId= bolNo 
			System.out.print("Enter "+(i+1)+".departmen No: ");
			int departmenNO = get_num();
			scanner.nextLine();
			System.out.print("Enter "+(i+1)+".departmen name: ");
			String DepartmenName = scanner.nextLine();
			departmen[i] = new Bolum(departmenNO,DepartmenName);	
			//bolumlerdeki teorik dersleri doldurduk.
			System.out.printf("Enter the number of theoretical courses for  %s departmen: ", DepartmenName);
			int TeoreticalNum = get_num();
			how_many_teo_there += TeoreticalNum;
			departmen[i].teorikdersler = new TeorikDers[TeoreticalNum];
			for (int t=0;t<TeoreticalNum;t++)
			{
				scanner.nextLine();
				System.out.printf("Enter name of theoretical course %d: ",(t+1));
				String teoName = scanner.nextLine();
				System.out.printf("Enter credits for course %s: ",teoName);
				int credit = get_num();
				departmen[i].teorikdersler[t] = new TeorikDers(departmenNO,teoName,credit);		
			}
			
			//bolumlerdeki pratik dersleri doldurduk.
			System.out.printf("Enter the number of practical courses for %s departmen:  ",DepartmenName );
			int PraticalNum = get_num();
			how_many_pra_there +=PraticalNum;
			departmen[i].pratikdersler = new PratikDers[PraticalNum];
			for (int p=0;p<PraticalNum;p++)
			{
				scanner.nextLine();
				System.out.printf("Enter name of practical course %d: ",(p+1));
				String praName = scanner.nextLine();
				System.out.printf("Enter credits for course %s: ",praName);
				int credit = get_num();
				departmen[i].pratikdersler[p] = new PratikDers(departmenNO,praName,credit);		
			}
			System.out.printf("Enter number of students for %s departmen: ",DepartmenName);
			int StudentNum = get_num();
			how_many_std_there += StudentNum;
			departmen[i].ogrenciler = new Ogrenci[StudentNum];
			
			//Teker teker ogrencilere eristim.
			for(int j=0;j<StudentNum;j++)
			{
				scanner.nextLine();
				System.out.printf("Enter %d. Student name: ",(j+1));
				String name = scanner.nextLine();
				System.out.printf("Enter %d. student's surname: ",(j+1));
				String surname = scanner.nextLine();
				System.out.printf("Enter %d. student's class level: ",(j+1));
				int StdLevel = get_num();
				departmen[i].ogrenciler[j] = new Ogrenci (departmenNO,StdLevel,name,surname);
					
			}
		}
		
		 while (true) {
	            System.out.println("\n--- MENU ---");
	            System.out.println("1. Print all information");
	            System.out.println("2. List all students");
	            System.out.println("3. Print all theoretical subjects");
	            System.out.println("4. Print all practical subjects");
	            System.out.println("5. Search for a student or course");
	            System.out.println("6. Exit");
	            System.out.print("Please choose an option: ");
	            int choice = get_num();
	            scanner.nextLine(); // Consume newline

	            switch (choice) {
	                case 1:
	                    print_all_info(departmen, DepartmenNum);
	                    break;
	                case 2:
	                    list_of_student(departmen, DepartmenNum);
	                    break;
	                case 3:
	                    print_teorical_subjects(departmen, DepartmenNum);
	                    break;
	                case 4:
	                    print_practical_subjects(departmen, DepartmenNum);
	                    break;
	                case 5:
	                    SearchSomething(departmen, DepartmenNum);
	                    break;
	                case 6:
	                    System.out.println("Exiting program. Goodbye!");
	                    return;
	                default:
	                    System.out.println("Invalid choice. Please try again.");
	            }
	        }
		
	}
	
	public static void print_all_info(Bolum[] departmen, int DepartmenNum)
	{
		for(int i=0; i<DepartmenNum; i++)
		{
			System.out.printf("\nDepartmen Id: %s  Departamen Name: %s\n\n", departmen[i].getBolNo(),departmen[i].getBolAd() );
			// O bolumdeki ogrencilere eristik
			for(int o=0; o< departmen[i].ogrenciler.length;o++)
			{
				System.out.printf("\t%d. Student: %d %s %s %d\n",(o+1),departmen[i].ogrenciler[o].getOgrID(),departmen[i].ogrenciler[o].getOgrAd(),departmen[i].ogrenciler[o].getOgrSoyad(),departmen[i].ogrenciler[o].getOgrSinif());	
			}
			//varsa yazdiracam yoksa Teorik dersler basligini bile yazdirmasin.
			if(departmen[i].teorikdersler.length>0)
			{
				System.out.println("\n\tTeorical lesson: ");
				for(int j=0; j<departmen[i].teorikdersler.length;j++)
				{
					System.out.printf("\t\t%d. Lesson: %d %s %d\n",(j+1),departmen[i].teorikdersler[j].getDersID(),departmen[i].teorikdersler[j].getdersAd(),departmen[i].teorikdersler[j].getDersKredi());
				}
			}
			
			if(departmen[i].pratikdersler.length>0)
			{
				System.out.println("\tPratical lesson: ");
				for(int j=0; j<departmen[i].pratikdersler.length;j++)
				{
					System.out.printf("\t\t%d. Lesson: %d %s %d\n",(j+1),departmen[i].pratikdersler[j].getDersID(),departmen[i].pratikdersler[j].getdersAd(),departmen[i].pratikdersler[j].getDersKredi());
				}
			}	
		}
		System.out.print("\nPress enter button for go the menu: ");
		scanner.nextLine();
	}
	
	public static void list_of_student(Bolum[] departmen, int DepartmenNum)
	{
		System.out.println("\nStudents Of The All Departamen: ");
		int counter =0; //tum ogrencileri yazdirdim mi diye kontrol etmek icin her yazdirdigim ogr icin +=1
		int classNum =1; //kacinci sinif
		while (counter != how_many_std_there)
		{
			int yazdim = 0; //surkli birinci sini 2. sinif yazisini yazmamak icin.
			for (int i=0; i< DepartmenNum; i++ )
			{
				// ayni bolumdeki tum orencileri geziyoruz.
				for(int j=0;j<departmen[i].ogrenciler.length;j++)
				{
					if(departmen[i].ogrenciler[j].getOgrSinif() == classNum)
					{
						counter +=1; // bir ogrenicin sinifini bulduk.
						if (yazdim==0)
						{
							System.out.println("\t\n"+classNum+" class' students: ");
						}
						yazdim = 1;
						System.out.printf("\t\t%d %s %s\n",departmen[i].ogrenciler[j].getOgrID(),departmen[i].ogrenciler[j].getOgrAd(),departmen[i].ogrenciler[j].getOgrSoyad());
					}
				}
			}
			classNum +=1; //tum bolumleri dasdim sonra bir sonraki siniftaki ogrencileri ariyorum.
		}
		System.out.print("\n\nPress enter button for go the menu: ");
		scanner.nextLine();	
	}
	
	public static void print_teorical_subjects(Bolum[] departmen, int DepartmenNum)
	{
		System.out.println("\nTeorical Subjects Of The All Departamen: ");
		int counter =0; //tum ogrencileri yazdirdim mi diye kontrol etmek icin her yazdirdigim ogr icin +=1
		int credit =1; // teroik dersin kac kredisi var onu kontrol edecez
		while (counter != how_many_teo_there)
		{
			int yazdim = 0; //surkli birinci sini 2. sinif yazisini yazmamak icin.
			for (int i=0; i< DepartmenNum; i++ )
			{
				// ayni bolumdeki tum orencileri geziyoruz.
				for(int j=0;j<departmen[i].teorikdersler.length ;j++)
				{
					if(departmen[i].teorikdersler[j].getDersKredi() == credit)
					{
						counter +=1; // bir ogrenicin sinifini bulduk.
						if (yazdim==0)
						{
							System.out.println("\n\t"+credit+" Credit's Subject: ");
						}
						yazdim = 1;
						System.out.printf("\t\t%d %s\n",departmen[i].teorikdersler[j].getBolNo(),departmen[i].teorikdersler[j].getdersAd());
					}
				}
			}
			credit +=1; //tum bolumleri dasdim sonra bir sonraki siniftaki ogrencileri ariyorum.
		}
		System.out.print("\nPress enter button for go the menu: ");
		scanner.nextLine();
	}
		
	public static void print_practical_subjects(Bolum[] departmen, int DepartmenNum)
	{
			System.out.println("\nPratical Subjects Of The All Departamen: ");
			int counter =0; //tum ogrencileri yazdirdim mi diye kontrol etmek icin her yazdirdigim ogr icin +=1
			int credit =1; // pratik dersin kac kredisi var onu kontrol edecez
			while (counter != how_many_pra_there)
			{
				int yazdim = 0; //surkli birinci sini 2. sinif yazisini yazmamak icin.
				for (int i=0; i< DepartmenNum; i++ )
				{
					// ayni bolumdeki tum orencileri geziyoruz.
					for(int j=0;j<departmen[i].pratikdersler.length ;j++)
					{
						if(departmen[i].pratikdersler[j].getDersKredi() == credit)
						{
							counter +=1; // bir ogrenicin sinifini bulduk.
							if (yazdim==0)
							{
								System.out.println("\n\t"+credit+" Credit's Subject: ");
							}
							yazdim = 1;
							System.out.printf("\t\t%d %s\n",departmen[i].pratikdersler[j].getBolNo(),departmen[i].pratikdersler[j].getdersAd());
						}
					}
				}
				credit +=1; //tum bolumleri dasdim sonra bir sonraki siniftaki ogrencileri ariyorum.
			}	
			System.out.print("\n\nPress enter button for go the menu: ");
			scanner.nextLine();
	  }
	
	public static void SearchSomething(Bolum[] departmen, int DepartmenNum)
	{
		System.out.print("\nEnter a word that you want to searching: ");
		String search = scanner.nextLine();
		System.out.println();
		int found =0;
		int not_there = 1; //hic bir yerde yoksa yok diye mesaj yazdiracam.
		for(int i=0; i<DepartmenNum; i++)
		{
			
			for(int o=0; o< departmen[i].ogrenciler.length;o++)
			{
				if (search.compareToIgnoreCase(departmen[i].ogrenciler[o].getOgrAd())==0)
				{
					not_there = 0; //buldum
					if(found ==0) //bu satiri sadece bir kere yazsin.
						System.out.print("That's student(s) has been found it! here's him/her information: ");
					System.out.printf("\n\tName: %s\n\tSurname:%s\n\tDepartmen:%s\n\tClass:%d\n\n",departmen[i].ogrenciler[o].getOgrAd(),departmen[i].ogrenciler[o].getOgrSoyad(),departmen[i].getBolAd(),departmen[i].ogrenciler[o].getOgrSinif());
					found++; //o isme sahip baska kisilerde olabilir o yuzden break yapmiyoruz.
				}
			}
		}
		found =0;
		for(int i=0; i<DepartmenNum; i++)
		{	
			for(int j=0; j<departmen[i].teorikdersler.length;j++)
			{
				if(search.compareToIgnoreCase(departmen[i].teorikdersler[j].getdersAd()) ==0)
				{
					not_there = 0;
					if (found ==0)
						System.out.println("That word has been found it:");
					System.out.printf("\tTeorical Subject's Name: %s\n\tTeorical Subject's Id:%d\n\tTeorical Subject's Departman:%s\n\n",departmen[i].teorikdersler[j].getdersAd(),departmen[i].teorikdersler[j].getDersID(),departmen[i].getBolAd() );
					found++;
				}
			}		
		}
		found =0;
		for(int i=0; i<DepartmenNum; i++)
		{		
				for(int j=0; j<departmen[i].pratikdersler.length;j++)
				{
					if(search.compareToIgnoreCase(departmen[i].pratikdersler[j].getdersAd()) ==0)
					{	
						not_there = 0;
						if(found == 0)
							System.out.println("That word has been found it:");
						System.out.printf("\tTeorical Subject's Name: %s\n\tTeorical Subject's Id:%d\n\tTeorical Subject's Departman:%s\n\n",departmen[i].pratikdersler[j].getdersAd(),departmen[i].pratikdersler[j].getDersID(),departmen[i].getBolAd() );
						found++;
					}
				}	
		}
		if(not_there ==1) //hic bir yerde yokmus.
		{
			System.out.println("\nWe haven't found that's word in student, teorical subject and pratical subject!!\n");
		}
		System.out.print("\nPress enter button for go the menu: ");
		scanner.nextLine();
	}
	
	public static int  get_num(){
		int num= 0;
		while (true)
		{
			try {
				num = scanner.nextInt();
				break;
			}catch(InputMismatchException e)
			{
				System.out.println("Wrong entry!! please enter a number: ");
				scanner.nextLine();
			}
		}
		return num;
		}
}