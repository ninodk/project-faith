package com.example.project_faith.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.project_faith.domain.*

@Database(entities = [Post::class, Comment::class,User::class, Conversation::class, Chat::class], version = 1, exportSchema = false)
abstract class FaithDatabase : RoomDatabase() {
    abstract val postDao: PostDao
    abstract val commentDao: CommentDao
    abstract val userDao: UserDao
    abstract val chatDao: ChatDao
    abstract val conversationDao: ConversationDao

    companion object {
        //Keeps the value of INSTANCE always up-to-date and stays the same for all execution threads
        //Value of volatile never gets cashed
        //Changes made by 1 thread, is immediately visible for other threads

        //Holds an instance of the database (when we get one) (SINGLETON)
        @Volatile
        private var INSTANCE: FaithDatabase? = null

        fun getInstance(context: Context): FaithDatabase {
            //Synchronized makes sure that only 1 execution thread gets to access this code
            //=> database gets initialized only once!!
            //this : we give ourselves access
            synchronized(this){
                //KT Smart Cast: Copy current value of INSTANCE to local var instance (only available for local vars)
                var instance = INSTANCE
                if(instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        FaithDatabase::class.java,
                        "faith_database"
                    )
                            //Migration strategy: existing db schema -> new db schema
                         // Delete and create strategy
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}