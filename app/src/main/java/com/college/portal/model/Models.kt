package com.college.portal.model

data class StudentProfile(val id: Long? = null, val authUserId: String? = null, val fullName: String = "", val studentId: String = "", val email: String = "", val phone: String = "", val classYear: String = "", val groupName: String = "", val department: String = "", val academicYear: String = "", val session: String = "", val branch: String = "", val bloodGroup: String = "", val fatherName: String = "", val motherName: String = "", val presentAddress: String = "", val permanentAddress: String = "", val avatarUrl: String? = null, val isApproved: Boolean = false, val profileCompleted: Boolean = false)
data class CollegeNotice(val id: Long, val title: String, val description: String, val category: String, val createdAt: String, val attachmentUrl: String? = null)
data class ClassSchedule(val id: Long, val day: String, val subject: String, val timeSlot: String, val room: String, val teacher: String)
data class SubjectMark(val subject: String, val marks: Int, val grade: String)
data class DirectoryMember(val id: Long, val name: String, val designation: String, val department: String, val photoUrl: String? = null, val category: String = "teacher", val phone: String? = null)
