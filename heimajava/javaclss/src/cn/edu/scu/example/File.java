package cn.edu.scu.example;

public class File extends FolderItem {
	private String ext;
	private int size;
	
	public File(String name, String ext, int size) {
		super(name);
		this.ext = ext;
		this.size = size;
	}

	public String getExtension() {
		return ext;
	}
	
	public void setExtension(String ext) {
		this.ext = ext;
	}
	
	public int getSize() {
		return size;
	}
		
	public void setSize(int size) {
		this.size = size;
	}

}
