/*package cn.edu.scu.example;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Folder folder = new Folder("C:");
		Folder subFolder = new Folder("Windows");
		folder.addFolderItem(subFolder);
		File explorer = new File("explorer", "exe", 1000);
		subFolder.addFolderItem(explorer);
		
		System.out.println(folder);
	}

}*/
package cn.edu.scu.example;

public class Test2 {

	public static void main(String[] args) {
		// 创建根目录
		Folder folder = new Folder("C:");

		// 创建子目录，并添加到根目录
		Folder subFolder1 = new Folder("Windows");
		folder.addFolderItem(subFolder1);

		// 在子目录中添加文件
		File explorer = new File("explorer", "exe", 1000);
		subFolder1.addFolderItem(explorer);

		// 创建另一个子目录
		Folder subFolder2 = new Folder("Program Files");
		folder.addFolderItem(subFolder2);

		// 在另一个子目录中添加文件
		File notepad = new File("notepad", "exe", 500);
		subFolder2.addFolderItem(notepad);

		// 创建更深层的子目录
		Folder subSubFolder = new Folder("Microsoft");
		subFolder2.addFolderItem(subSubFolder);

		// 在更深层的子目录中添加文件
		File word = new File("word", "exe", 1200);
		subSubFolder.addFolderItem(word);

		Folder moresubSubFolder = new Folder("nextMicrosoft");
		subSubFolder.addFolderItem(moresubSubFolder);

		File word2 = new File("word2", "exe", 1200);
		moresubSubFolder.addFolderItem(word2);
		// 打印整个目录结构
		System.out.println(folder);
	}
}

