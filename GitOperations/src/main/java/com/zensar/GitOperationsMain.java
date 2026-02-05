package com.zensar;

import java.io.File;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;

public class GitOperationsMain {

	private static Repository oracleGitRepo;
	private static String REPO_BASE_PATH = "C:/Anand/Ongoing_trainings/GIT_Batch/oracle-project";
	public static void main(String[] args) throws Exception {
		//createGitRepo();
		openGitRepo();
		commitIntoGitRepo();
	}

	private static void commitIntoGitRepo() throws Exception {
		Git git = Git.wrap(oracleGitRepo);
		git.add().addFilepattern("*.sql");
		//git.add(new File(REPO_BASE_PATH + "/abc.sql")); // Add files to the index
		git.commit().setMessage("Legacy Sql files committed")
		.call(); // Commit changes
		git.close(); // Close the Git object
		System.out.println("Files committed");
	}
	
	private static void openGitRepo() throws Exception {
		oracleGitRepo = new FileRepositoryBuilder()
		    .setGitDir(new File(REPO_BASE_PATH + "/.git"))
		    .build();		
		System.out.println("Repo opened");
	}
	
	private static void createGitRepo() throws Exception {
		oracleGitRepo = FileRepositoryBuilder.create(
		    new File(REPO_BASE_PATH + "/.git"));
		oracleGitRepo.create();
		System.out.println("Repo created");

	}

}
