/*package cn.edu.scu.example;

import java.util.*;

public class Folder extends FolderItem {
	private Vector<FolderItem> list;
	
	public Folder(String name) {
		super(name);
		list = new Vector<FolderItem>();
	}

	public void addFolderItem(FolderItem item) {
		list.add(item);
	}
	
	public void removeFolderItem(FolderItem item) {
		list.remove(item);
	}
	
	public FolderItem getFolderItem(int index) {
		return list.get(index);
	}
	
	public int getNumberOfFolderItems() {
		return list.size();
	}
	public String toString(String name){
		String contents = name + "//";
		for(FolderItem item : list){
			if(item instanceof  Folder){
				contents += item;
			}
			else if(item instanceof File){
				contents += item;
			}
		}
	}
}*/
package cn.edu.scu.example;

import java.util.*;

public class Folder extends FolderItem {
	private Vector<FolderItem> list;

	public Folder(String name) {
		super(name);
		list = new Vector<FolderItem>();
	}

	public void addFolderItem(FolderItem item) {
		list.add(item);
	}

	public void removeFolderItem(FolderItem item) {
		list.remove(item);
	}

	public FolderItem getFolderItem(int index) {
		return list.get(index);
	}

	public int getNumberOfFolderItems() {
		return list.size();
	}

	@Override
	public String toString() {
		return toStringHelper(0);  // 从根目录开始，层级为0
	}

	// 帮助方法用于递归生成目录结构
	private String toStringHelper(int level) {
		StringBuilder contents = new StringBuilder();
		String indent = "  ".repeat(level);  // 每个层级增加两个空格的缩进

		contents.append(indent).append(getName()).append("//\n");

		// 遍历每个文件夹项，如果是文件夹，则递归调用toStringHelper；如果是文件，则直接输出
		for (FolderItem item : list) {
			if (item instanceof Folder) {
				contents.append(((Folder) item).toStringHelper(level + 1));  // 递归进入子文件夹
			} else if (item instanceof File) {
				contents.append(indent).append("  ").append(item).append("\n");  // 文件直接输出
			}
		}
		return contents.toString();
	}
}