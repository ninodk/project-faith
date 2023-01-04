package com.example.project_faith

import android.util.Log
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.project_faith.database.*

import com.example.project_faith.domain.Post
import org.junit.Assert.assertEquals
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException


/**
 * This is not meant to be a full set of tests. For simplicity, most of your samples do not
 * include tests. However, when building the Room, it is helpful to make sure it works before
 * adding the UI.
 */

@RunWith(AndroidJUnit4::class)
class FaithDatabaseTest {

    private lateinit var postDao: PostDao
    private lateinit var commentDao: CommentDao
    private lateinit var userDao: UserDao
    private lateinit var conversationDao: ConversationDao
    private lateinit var chatDao: ChatDao
    private lateinit var db: FaithDatabase

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        // Using an in-memory database because the information stored here disappears when the
        // process is killed.
        db = Room.inMemoryDatabaseBuilder(context, FaithDatabase::class.java)
            // Allowing main thread queries, just for testing.
            .allowMainThreadQueries()
            .build()
        postDao = db.postDao
        commentDao = db.commentDao
        userDao = db.userDao
        conversationDao = db.conversationDao
        chatDao = db.chatDao
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertAndGetPost() {
        val post = Post()
        post.description = "first post"
        Log.i("PostTest", "$post.postId")
        postDao.insert(post)

        assertEquals("first post", post.description)
    }
}