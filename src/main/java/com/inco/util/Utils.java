package com.inco.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

import com.arq.inco.core.ApplicationContextProvider;
import com.arq.inco.core.ArqIncoException;
import com.arq.inco.core.ExceptionType;

public class Utils {

	private static final Logger logger = LoggerFactory.getLogger(Utils.class);

	public static boolean createDirectories(String pathDirectory) {
		Path path = Paths.get(pathDirectory);
		return createDirectories(path);
	}

	public static boolean createDirectories(Path path) {
		try {
			Files.createDirectories(path);
			return true;
		} catch (IOException e) {
			logger.error("Error al crear directorio raiz " + e.getMessage());
			return false;
		}
	}

	public static String buldFilePath(String pathProcess, String folderId) {
		try {
			ApplicationContext context = ApplicationContextProvider.getApplicationContext();
			Environment env = context.getEnvironment();
			String pathRoot = env.getProperty("com.arq.inco.msdoc.path");
			pathRoot = pathRoot.endsWith("/") ? pathRoot : pathRoot.concat("/");
			pathProcess = pathProcess.endsWith("/") ? pathProcess : pathProcess.concat("/");
			return new StringBuilder(pathRoot).append(pathProcess).append(folderId).toString();
		} catch (Exception e) {
			logger.error("Error al crear el path del recurso " + e.getMessage());
			throw new ArqIncoException(ExceptionType.ERROR_APPLICATION, "Error al crear el path del recurso");
		}

	}

}
