package ghidrapc98;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import ghidra.app.util.Option;
import ghidra.framework.store.LockException;
import ghidra.program.model.address.AddressOverflowException;
import ghidra.program.model.address.AddressSpace;
import ghidra.program.model.listing.Program;
import ghidra.program.model.mem.MemoryConflictException;
import ghidra.program.model.symbol.SourceType;
import ghidra.program.model.symbol.Symbol;
import ghidra.program.model.symbol.SymbolTable;
import ghidra.util.Msg;
import ghidra.util.exception.CancelledException;
import ghidra.util.exception.DuplicateNameException;
import ghidra.util.exception.InvalidInputException;
import ghidra.util.task.TaskMonitor;

public class PC98Disk {
	public byte[] ipl;
	public byte[] diskbytes;
	
	public PC98Disk(InputStream bytes) throws IOException {
		
		ipl = bytes.readNBytes(256);
		diskbytes = bytes.readAllBytes();
		int disklen = diskbytes.length;

		Msg.info("PC98Disk", "PC98 disk loaded. Size: " + disklen);
	}

    

}
