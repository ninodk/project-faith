package com.example.project_faith.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.project_faith.domain.*

/**
 * Goal of this class
 *      Deliver a database, without the need to instantiate one
 * Declaring entities in the @database annotation
 *      Telling the DB which entities we use
 */
@Database(entities = [Post::class, Comment::class,User::class, Conversation::class, Chat::class], version = 2, exportSchema = false)
abstract class FaithDatabase : RoomDatabase() {
    /**
     * Declaring our DAOs to establish interaction with our database
     */
    abstract val postDao: PostDao
    abstract val commentDao: CommentDao
    abstract val userDao: UserDao
    abstract val chatDao: ChatDao
    abstract val conversationDao: ConversationDao
    /**
     * Companion Object
     *      Gives visitors access to methods without the need to instantiate given classes
     */
    companion object {
        /**
         * @Volatile annotation
         *      Keeps the value of INSTANCE always up-to-date and stays the same for all execution threads
         *      Value of volatile never gets cashed
         *      All read/write operations are done to and from the main memory
         *          Changes made by 1 thread, is immediately visible for other threads
         *          Two thread who are updating the same entity in cache memory is not possible to happen
         * INSTANCE holds an instance of the database (from the moment we have one) (SINGLETON)
         *      Let us avoid opening repeatedly a connection with our database => expensive case
         */
        @Volatile
        private var INSTANCE: FaithDatabase? = null

        /**
         * Using a database builder, needs a context
         *      @param: context
         */
        fun getInstance(context: Context): FaithDatabase {
            //
            //
            //
            /**
             * Synchronized block
             *      Makes sure that only 1 execution thread gets to access this code
             *          => database gets initialized only once!!
             *          (in more complex cases, more then 1 thread can access a database)
             *      @param: this
             *          We give ourselves access
             */
            synchronized(this){
                /**
                 * KT Smart Cast
                 *      Making sure we always return a FaithDatabase
                 *      Copies the current value of INSTANCE to local var instance
                 *          Only available for local vars. Not for class vars.
                 */
                var instance = INSTANCE
                if(instance == null){
                    /**
                     * instance null? => using the Database Builder from RoomDB
                     *      @param: application context
                     *      @param: FaithDatabase
                     *          Database we want to be build
                     *      @param: name of the database we want
                     */
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        FaithDatabase::class.java,
                        "faith_database"
                    )
                        /**
                         * Migration strategy
                         *      Migration is the conversation of existing tables to a new database schema
                         *          Example: changing the amount or type of columns
                         *      Migration Object
                         *          Object that defines how all your rows from your old schema willl be converted to your new
                         *          When a user upgrades the app version with a database schema to a newer one with a newer database schema, the data will not be lost
                         *      @method: .fallbackToDestructiveMigration()
                         *          Delete and create strategy
                         */
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}